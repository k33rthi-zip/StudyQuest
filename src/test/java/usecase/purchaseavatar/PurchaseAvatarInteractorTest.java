package usecase.purchaseavatar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import entity.StudyCharacter;
import entity.Wardrobe;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Purchase Avatar interactor.
 *
 * <p>Uses a fake data access object and a recording presenter to isolate
 * and test the interactor's business logic.
 */
class PurchaseAvatarInteractorTest {

  /**
   * A simple in-memory stand-in for the data access layer.
   */
  private static final class FakePurchaseAvatarDao
      implements PurchaseAvatarUserDataAccessInterface {

    private final StudyCharacter character = new StudyCharacter(200, new Wardrobe());

    @Override
    public StudyCharacter getCharacter() {
      return character;
    }
  }

  /**
   * Records which presenter method the interactor called.
   */
  private static final class RecordingPresenter implements PurchaseAvatarOutputBoundary {

    private PurchaseAvatarOutputData success;
    private String error;

    @Override
    public void prepareSuccessView(PurchaseAvatarOutputData outputData) {
      success = outputData;
      error = null;
    }

    @Override
    public void prepareFailView(String errorMessage) {
      error = errorMessage;
      success = null;
    }
  }

  /**
   * Verifies that an unowned avatar can be successfully purchased
   * and moved to the purchased avatars list.
   */
  @Test
  void successPurchasesUnownedAvatar() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final PurchaseAvatarInteractor interactor = new PurchaseAvatarInteractor(dao, presenter);

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
    assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
  }

  /**
   * Verifies that purchasing an avatar deducts the correct number of coins
   * and that the presenter receives the updated coin balance.
   */
  @Test
  void purchasingAvatarDeductsCoins() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new PurchaseAvatarInteractor(dao, presenter)
        .execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(100, dao.getCharacter().getCoins());
    assertEquals(100, presenter.success.getCoins());
  }

  /**
   * Verifies that purchasing an avatar updates the purchased and unpurchased
   * avatar lists in both the wardrobe and output data.
   */
  @Test
  void purchasingAvatarUpdatesOwnershipLists() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    new PurchaseAvatarInteractor(dao, presenter)
        .execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(purchasedCount + 1, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount - 1, wardrobe.getUnpurchasedAvatars().size());

    assertEquals(purchasedCount + 1, presenter.success.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount - 1, presenter.success.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that the user can purchase multiple avatars when sufficient
   * coins are available.
   */
  @Test
  void userCanPurchaseMultipleAvatars() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final PurchaseAvatarInteractor interactor = new PurchaseAvatarInteractor(dao, presenter);

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
    assertEquals(100, dao.getCharacter().getCoins());

    interactor.execute(new PurchaseAvatarInputData("June"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
    assertNotNull(wardrobe.getPurchasedAvatar("June"));

    assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
    assertNull(wardrobe.getUnpurchasedAvatar("June"));

    assertEquals(0, dao.getCharacter().getCoins());
    assertEquals(0, presenter.success.getCoins());
  }

  /**
   * Verifies that a purchase fails when the user has insufficient coins
   * and that the wardrobe and coin balance remain unchanged.
   */
  @Test
  void insufficientCoinsFails() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final PurchaseAvatarInteractor interactor = new PurchaseAvatarInteractor(dao, presenter);

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    interactor.execute(new PurchaseAvatarInputData("Otis"));
    interactor.execute(new PurchaseAvatarInputData("June"));

    assertEquals(0, dao.getCharacter().getCoins());

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Rocco"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertNull(wardrobe.getPurchasedAvatar("Rocco"));
    assertNotNull(wardrobe.getUnpurchasedAvatar("Rocco"));

    assertEquals(0, dao.getCharacter().getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that an already purchased avatar cannot be purchased
   * and that ownership and coin balance remain unchanged.
   */
  @Test
  void alreadyPurchasedAvatarFails() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    new PurchaseAvatarInteractor(dao, presenter)
        .execute(new PurchaseAvatarInputData("Mike"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, dao.getCharacter().getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that an avatar cannot be purchased twice and that a duplicate
   * purchase does not deduct additional coins.
   */
  @Test
  void purchasingSameAvatarTwiceFails() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final PurchaseAvatarInteractor interactor = new PurchaseAvatarInteractor(dao, presenter);

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
    assertEquals(100, dao.getCharacter().getCoins());

    int purchasedCount = wardrobe.getPurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(100, dao.getCharacter().getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
  }

  /**
   * Verifies that a nonexistent avatar cannot be purchased and that
   * the wardrobe and coin balance remain unchanged.
   */
  @Test
  void nonexistentAvatarFails() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    new PurchaseAvatarInteractor(dao, presenter)
        .execute(new PurchaseAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, dao.getCharacter().getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that an empty avatar name is rejected without modifying
   * the wardrobe or deducting coins.
   */
  @Test
  void emptyAvatarNameFails() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    new PurchaseAvatarInteractor(dao, presenter)
        .execute(new PurchaseAvatarInputData(""));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, dao.getCharacter().getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that purchasing an avatar does not automatically change
   * the currently equipped avatar.
   */
  @Test
  void purchasingAvatarDoesNotChangeEquippedAvatar() {
    final FakePurchaseAvatarDao dao = new FakePurchaseAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    String currentAvatarName = wardrobe.getCurrentAvatar().getAvatarName();

    new PurchaseAvatarInteractor(dao, presenter)
        .execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));

    assertEquals(currentAvatarName, wardrobe.getCurrentAvatar().getAvatarName());
  }
}
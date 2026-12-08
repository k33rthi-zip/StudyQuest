package usecase.purchaseavatar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import dataaccess.InMemoryPurchaseAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for the Purchase Avatar interactor working with real data access objects.
 *
 * <p>Only the presenter is replaced with a test stand-in.
 */
class PurchaseAvatarInteractorIntegrationTest {

  private Wardrobe wardrobe;
  private StudyCharacter character;
  private RecordingPresenter presenter;
  private PurchaseAvatarInputBoundary interactor;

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
   * Initializes the entities, data access objects, presenter, and interactor before each test.
   */
  @BeforeEach
  void setUp() {
    wardrobe = new Wardrobe();
    character = new StudyCharacter(200, wardrobe);

    User user = new User("student", "password", character, new ArrayList<>());

    InMemoryViewAccountDataAccessObject viewAccountDao =
        new InMemoryViewAccountDataAccessObject(user);

    InMemoryPurchaseAvatarDataAccessObject dao =
        new InMemoryPurchaseAvatarDataAccessObject(viewAccountDao);

    presenter = new RecordingPresenter();
    interactor = new PurchaseAvatarInteractor(dao, presenter);
  }

  /**
   * Verifies that an unpurchased avatar can be successfully purchased
   * and moved to the purchased avatars list.
   */
  @Test
  void successTestAvatarIsPurchased() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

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
  void successTestCoinBalanceIsUpdated() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(100, character.getCoins());
    assertEquals(100, presenter.success.getCoins());
  }

  /**
   * Verifies that purchasing an avatar updates the purchased and unpurchased
   * avatar lists in both the wardrobe and output data.
   */
  @Test
  void successTestAvatarOwnershipIsUpdated() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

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
  void successTestUserPurchasesMultipleAvatars() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(100, character.getCoins());

    interactor.execute(new PurchaseAvatarInputData("June"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
    assertNotNull(wardrobe.getPurchasedAvatar("June"));

    assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
    assertNull(wardrobe.getUnpurchasedAvatar("June"));

    assertEquals(0, character.getCoins());
    assertEquals(0, presenter.success.getCoins());
  }

  /**
   * Verifies that a purchase fails when the user has insufficient coins
   * and that the wardrobe and coin balance remain unchanged.
   */
  @Test
  void failureTestInsufficientCoins() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));
    interactor.execute(new PurchaseAvatarInputData("June"));

    assertEquals(0, character.getCoins());

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Rocco"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertNull(wardrobe.getPurchasedAvatar("Rocco"));
    assertNotNull(wardrobe.getUnpurchasedAvatar("Rocco"));

    assertEquals(0, character.getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that an already purchased avatar cannot be purchased
   * and that ownership and coin balance remain unchanged.
   */
  @Test
  void failureTestAlreadyPurchasedAvatarCannotBePurchased() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Mike"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, character.getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that an avatar cannot be purchased twice and that a duplicate
   * purchase does not deduct additional coins.
   */
  @Test
  void failureTestAvatarCannotBePurchasedTwice() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(100, character.getCoins());

    int purchasedCount = wardrobe.getPurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(100, character.getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
  }

  /**
   * Verifies that a nonexistent avatar cannot be purchased and that
   * the wardrobe and coin balance remain unchanged.
   */
  @Test
  void failureTestNonexistentAvatarCannotBePurchased() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, character.getCoins());

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }

  /**
   * Verifies that an empty avatar name is rejected without deducting coins.
   */
  @Test
  void failureTestEmptyAvatarName() {
    interactor.execute(new PurchaseAvatarInputData(""));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, character.getCoins());
  }

  /**
   * Verifies that purchasing an avatar does not automatically change
   * the currently equipped avatar.
   */
  @Test
  void successTestCurrentAvatarRemainsUnchanged() {
    String currentAvatarName = wardrobe.getCurrentAvatar().getAvatarName();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));

    assertEquals(currentAvatarName, wardrobe.getCurrentAvatar().getAvatarName());
  }
}
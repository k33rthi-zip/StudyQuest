package usecase.purchaseavatar;

import static org.junit.jupiter.api.Assertions.*;

import dataaccess.InMemoryPurchaseAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

/**
 * Integration tests for the Purchase Avatar interactor working with
 * real data access objects. Only the presenter is a test stand-in.
 */
class PurchaseAvatarInteractorIntegrationTest {

  private Wardrobe wardrobe;
  private StudyCharacter character;
  private RecordingPresenter presenter;
  private PurchaseAvatarInputBoundary interactor;

  /**
   * Records what the interactor told the presenter.
   */
  private static final class RecordingPresenter
      implements PurchaseAvatarOutputBoundary {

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

  @BeforeEach
  void setUp() {
    wardrobe = new Wardrobe();
    character = new StudyCharacter(200, wardrobe);

    User user = new User(
        "student", "password", character, new ArrayList<>());

    InMemoryViewAccountDataAccessObject viewAccountDao =
        new InMemoryViewAccountDataAccessObject(user);

    InMemoryPurchaseAvatarDataAccessObject dao =
        new InMemoryPurchaseAvatarDataAccessObject(viewAccountDao);

    presenter = new RecordingPresenter();
    interactor = new PurchaseAvatarInteractor(dao, presenter);
  }

  @Test
  void successTest_avatarIsPurchased() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
    assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
  }

  @Test
  void successTest_coinBalanceIsUpdated() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(100, character.getCoins());
    assertEquals(100, presenter.success.getCoins());
  }

  @Test
  void successTest_avatarOwnershipIsUpdated() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(purchasedCount + 1,
        wardrobe.getPurchasedAvatars().size());

    assertEquals(unpurchasedCount - 1,
        wardrobe.getUnpurchasedAvatars().size());

    assertEquals(purchasedCount + 1,
        presenter.success.getPurchasedAvatars().size());

    assertEquals(unpurchasedCount - 1,
        presenter.success.getUnpurchasedAvatars().size());
  }

  @Test
  void successTest_userPurchasesMultipleAvatars() {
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

  @Test
  void failureTest_insufficientCoins() {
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

    assertEquals(purchasedCount,
        wardrobe.getPurchasedAvatars().size());

    assertEquals(unpurchasedCount,
        wardrobe.getUnpurchasedAvatars().size());
  }

  @Test
  void failureTest_alreadyPurchasedAvatarCannotBePurchased() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Mike"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, character.getCoins());

    assertEquals(purchasedCount,
        wardrobe.getPurchasedAvatars().size());

    assertEquals(unpurchasedCount,
        wardrobe.getUnpurchasedAvatars().size());
  }

  @Test
  void failureTest_avatarCannotBePurchasedTwice() {
    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(100, character.getCoins());

    int purchasedCount = wardrobe.getPurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(100, character.getCoins());

    assertEquals(purchasedCount,
        wardrobe.getPurchasedAvatars().size());
  }

  @Test
  void failureTest_nonexistentAvatarCannotBePurchased() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new PurchaseAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, character.getCoins());

    assertEquals(purchasedCount,
        wardrobe.getPurchasedAvatars().size());

    assertEquals(unpurchasedCount,
        wardrobe.getUnpurchasedAvatars().size());
  }

  @Test
  void failureTest_emptyAvatarName() {
    interactor.execute(new PurchaseAvatarInputData(""));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(200, character.getCoins());
  }

  @Test
  void successTest_currentAvatarRemainsUnchanged() {
    String currentAvatarName =
        wardrobe.getCurrentAvatar().getAvatarName();

    interactor.execute(new PurchaseAvatarInputData("Otis"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertNotNull(wardrobe.getPurchasedAvatar("Otis"));

    assertEquals(currentAvatarName,
        wardrobe.getCurrentAvatar().getAvatarName());
  }
}

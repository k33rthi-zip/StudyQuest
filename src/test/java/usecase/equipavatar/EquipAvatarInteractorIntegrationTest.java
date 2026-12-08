package usecase.equipavatar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import dataaccess.InMemoryEquipAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for the Equip Avatar interactor working with real data access objects.
 *
 * <p>Only the presenter is replaced with a test stand-in.
 */
class EquipAvatarInteractorIntegrationTest {

  private Wardrobe wardrobe;
  private StudyCharacter character;
  private RecordingPresenter presenter;
  private EquipAvatarInputBoundary interactor;

  /**
   * Records which presenter method the interactor called.
   */
  private static final class RecordingPresenter implements EquipAvatarOutputBoundary {

    private EquipAvatarOutputData success;
    private String error;

    @Override
    public void prepareSuccessView(EquipAvatarOutputData outputData) {
      success = outputData;
    }

    @Override
    public void prepareFailView(String errorMessage) {
      error = errorMessage;
    }
  }

  /**
   * Initializes the entities, data access objects, presenter, and interactor before each test.
   */
  @BeforeEach
  void setUp() {
    wardrobe = new Wardrobe();
    character = new StudyCharacter(100, wardrobe);

    User user = new User("student", "password", character, new ArrayList<>());

    InMemoryViewAccountDataAccessObject viewAccountDao =
        new InMemoryViewAccountDataAccessObject(user);

    InMemoryEquipAvatarDataAccessObject dao =
        new InMemoryEquipAvatarDataAccessObject(viewAccountDao);

    presenter = new RecordingPresenter();
    interactor = new EquipAvatarInteractor(dao, presenter);
  }

  /**
   * Verifies that a purchased avatar is successfully equipped and that the presenter
   * receives the correct avatar.
   */
  @Test
  void successTestAvatarIsEquipped() {
    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals("Mike", wardrobe.getCurrentAvatar().getAvatarName());
    assertEquals("Mike", presenter.success.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that the user can switch between purchased avatars.
   */
  @Test
  void successTestUserSwitchesBetweenAvatars() {
    interactor.execute(new EquipAvatarInputData("Mike"));

    assertEquals("Mike", wardrobe.getCurrentAvatar().getAvatarName());

    interactor.execute(new EquipAvatarInputData("Daisy"));

    assertNull(presenter.error);
    assertEquals("Daisy", wardrobe.getCurrentAvatar().getAvatarName());
    assertEquals("Daisy", presenter.success.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that a previously equipped avatar can be equipped again.
   */
  @Test
  void successTestPreviouslyEquippedAvatarCanBeEquippedAgain() {
    interactor.execute(new EquipAvatarInputData("Mike"));
    interactor.execute(new EquipAvatarInputData("Viv"));

    assertNull(presenter.error);
    assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
    assertEquals("Viv", presenter.success.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that an unpurchased avatar cannot be equipped and that the currently
   * equipped avatar remains unchanged.
   */
  @Test
  void failureTestUnpurchasedAvatarCannotBeEquipped() {
    interactor.execute(new EquipAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);
    assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that a nonexistent avatar cannot be equipped and that the currently
   * equipped avatar remains unchanged.
   */
  @Test
  void failureTestNonexistentAvatarCannotBeEquipped() {
    interactor.execute(new EquipAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);
    assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that equipping an avatar does not deduct coins from the user's balance.
   */
  @Test
  void successTestCoinBalanceRemainsUnchanged() {
    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(100, character.getCoins());
  }

  /**
   * Verifies that equipping an avatar does not change the number of purchased
   * or unpurchased avatars in the wardrobe.
   */
  @Test
  void successTestAvatarOwnershipRemainsUnchanged() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }
}

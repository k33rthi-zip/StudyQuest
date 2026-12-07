package usecase.equipavatar;

import static org.junit.jupiter.api.Assertions.*;

import dataaccess.InMemoryEquipAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

/**
 * Integration tests for the Equip Avatar interactor working with
 * real data access objects. Only the presenter is a test stand-in.
 */
class EquipAvatarInteractorIntegrationTest {

  private Wardrobe wardrobe;
  private StudyCharacter character;
  private RecordingPresenter presenter;
  private EquipAvatarInputBoundary interactor;

  /**
   * Records what the interactor told the presenter.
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

  @Test
  void successTest_avatarIsEquipped() {
    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals("Mike", wardrobe.getCurrentAvatar().getAvatarName());
    assertEquals("Mike", presenter.success.getCurrentAvatar().getAvatarName());
  }

  @Test
  void successTest_userSwitchesBetweenAvatars() {
    interactor.execute(new EquipAvatarInputData("Mike"));

    assertEquals("Mike", wardrobe.getCurrentAvatar().getAvatarName());

    interactor.execute(new EquipAvatarInputData("Daisy"));

    assertNull(presenter.error);
    assertEquals("Daisy", wardrobe.getCurrentAvatar().getAvatarName());
    assertEquals("Daisy", presenter.success.getCurrentAvatar().getAvatarName());
  }

  @Test
  void successTest_previouslyEquippedAvatarCanBeEquippedAgain() {
    interactor.execute(new EquipAvatarInputData("Mike"));
    interactor.execute(new EquipAvatarInputData("Viv"));

    assertNull(presenter.error);
    assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
    assertEquals("Viv", presenter.success.getCurrentAvatar().getAvatarName());
  }

  @Test
  void failureTest_unpurchasedAvatarCannotBeEquipped() {
    interactor.execute(new EquipAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);
    assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
  }

  @Test
  void failureTest_nonexistentAvatarCannotBeEquipped() {
    interactor.execute(new EquipAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);
    assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
  }

  @Test
  void successTest_coinBalanceRemainsUnchanged() {
    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(100, character.getCoins());
  }

  @Test
  void successTest_avatarOwnershipRemainsUnchanged() {
    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());
  }
}

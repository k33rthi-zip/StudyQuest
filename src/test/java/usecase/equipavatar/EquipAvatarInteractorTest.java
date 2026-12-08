package usecase.equipavatar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import entity.StudyCharacter;
import entity.Wardrobe;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Equip Avatar interactor.
 *
 * <p>Uses a fake data access object and a recording presenter to isolate
 * and test the interactor's business logic.
 */
class EquipAvatarInteractorTest {

  /**
   * A simple in-memory stand-in for the data access layer.
   */
  private static final class FakeEquipAvatarDao
      implements EquipAvatarUserDataAccessInterface {

    private final StudyCharacter character =
        new StudyCharacter(100, new Wardrobe());

    @Override
    public StudyCharacter getCharacter() {
      return character;
    }
  }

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
   * Verifies that a purchased avatar is successfully equipped and that
   * the presenter receives the correct avatar.
   */
  @Test
  void successEquipsPurchasedAvatar() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final EquipAvatarInteractor interactor = new EquipAvatarInteractor(dao, presenter);

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(
        "Mike", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());

    assertEquals("Mike", presenter.success.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that an unpurchased avatar cannot be equipped and that
   * the currently equipped avatar remains unchanged.
   */
  @Test
  void unpurchasedAvatarFails() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(
        "Viv", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that a nonexistent avatar cannot be equipped.
   */
  @Test
  void nonexistentAvatarFails() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(
        "Viv", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that an empty avatar name is rejected and that the
   * currently equipped avatar remains unchanged.
   */
  @Test
  void emptyAvatarNameFails() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData(""));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals(
        "Viv", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that the user can switch between purchased avatars and
   * that the presenter receives the newly equipped avatar.
   */
  @Test
  void userCanSwitchBetweenPurchasedAvatars() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final EquipAvatarInteractor interactor = new EquipAvatarInteractor(dao, presenter);

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertEquals(
        "Mike", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());

    interactor.execute(new EquipAvatarInputData("Daisy"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(
        "Daisy", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());

    assertEquals("Daisy", presenter.success.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that a previously equipped avatar can be equipped again.
   */
  @Test
  void previouslyEquippedAvatarCanBeEquippedAgain() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final EquipAvatarInteractor interactor = new EquipAvatarInteractor(dao, presenter);

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertEquals(
        "Mike", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());

    interactor.execute(new EquipAvatarInputData("Viv"));

    assertNull(presenter.error);

    assertEquals(
        "Viv", dao.getCharacter().getWardrobe().getCurrentAvatar().getAvatarName());

    assertEquals("Viv", presenter.success.getCurrentAvatar().getAvatarName());
  }

  /**
   * Verifies that equipping an avatar does not deduct coins from
   * the user's balance.
   */
  @Test
  void equippingAvatarDoesNotDeductCoins() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);
    assertEquals(100, dao.getCharacter().getCoins());
  }

  /**
   * Verifies that equipping an avatar does not modify the number
   * of purchased or unpurchased avatars in the wardrobe.
   */
  @Test
  void equippingAvatarDoesNotChangeOwnership() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    Wardrobe wardrobe = dao.getCharacter().getWardrobe();

    int purchasedCount = wardrobe.getPurchasedAvatars().size();
    int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
    assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());

    assertNotNull(wardrobe.getPurchasedAvatar("Mike"));
    assertNotNull(wardrobe.getUnpurchasedAvatar("Otis"));
  }
}

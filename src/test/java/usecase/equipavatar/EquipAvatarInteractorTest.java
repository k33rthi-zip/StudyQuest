package usecase.equipavatar;

import static org.junit.jupiter.api.Assertions.*;

import entity.StudyCharacter;
import entity.Wardrobe;
import org.junit.jupiter.api.Test;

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
  private static final class RecordingPresenter
      implements EquipAvatarOutputBoundary {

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

  @Test
  void successEquipsPurchasedAvatar() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final EquipAvatarInteractor interactor =
        new EquipAvatarInteractor(dao, presenter);

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals("Mike", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());

    assertEquals("Mike",
        presenter.success.getCurrentAvatar().getAvatarName());
  }

  @Test
  void unpurchasedAvatarFails() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData("Otis"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals("Viv", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());
  }

  @Test
  void nonexistentAvatarFails() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData("UnknownAvatar"));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals("Viv", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());
  }

  @Test
  void emptyAvatarNameFails() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();

    new EquipAvatarInteractor(dao, presenter)
        .execute(new EquipAvatarInputData(""));

    assertNotNull(presenter.error);
    assertNull(presenter.success);

    assertEquals("Viv", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());
  }

  @Test
  void userCanSwitchBetweenPurchasedAvatars() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final EquipAvatarInteractor interactor =
        new EquipAvatarInteractor(dao, presenter);

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertEquals("Mike", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());

    interactor.execute(new EquipAvatarInputData("Daisy"));

    assertNull(presenter.error);
    assertNotNull(presenter.success);

    assertEquals("Daisy", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());

    assertEquals("Daisy",
        presenter.success.getCurrentAvatar().getAvatarName());
  }

  @Test
  void previouslyEquippedAvatarCanBeEquippedAgain() {
    final FakeEquipAvatarDao dao = new FakeEquipAvatarDao();
    final RecordingPresenter presenter = new RecordingPresenter();
    final EquipAvatarInteractor interactor =
        new EquipAvatarInteractor(dao, presenter);

    interactor.execute(new EquipAvatarInputData("Mike"));

    assertEquals("Mike", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());

    interactor.execute(new EquipAvatarInputData("Viv"));

    assertNull(presenter.error);

    assertEquals("Viv", dao.getCharacter()
        .getWardrobe().getCurrentAvatar().getAvatarName());

    assertEquals("Viv",
        presenter.success.getCurrentAvatar().getAvatarName());
  }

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

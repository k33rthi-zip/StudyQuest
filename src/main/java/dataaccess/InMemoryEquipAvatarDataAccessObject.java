package dataaccess;

import entity.StudyCharacter;
import usecase.equipavatar.EquipAvatarUserDataAccessInterface;

/**
 * In-memory data access for the Equip Avatar use case.
 */
public class InMemoryEquipAvatarDataAccessObject
    implements EquipAvatarUserDataAccessInterface {

  private final InMemoryViewAccountDataAccessObject userDataAccess;

  /**
   * Constructs an InMemoryEquipAvatarDataAccessObject.
   *
   * @param userDataAccess the data access object that tracks the current user
   */
  public InMemoryEquipAvatarDataAccessObject(InMemoryViewAccountDataAccessObject userDataAccess) {
    this.userDataAccess = userDataAccess;
  }

  @Override
  public StudyCharacter getCharacter() {
    if (userDataAccess.getCurrentUser() == null) {
      return null;
    }

    return userDataAccess.getCurrentUser().getCharacter();
  }
}
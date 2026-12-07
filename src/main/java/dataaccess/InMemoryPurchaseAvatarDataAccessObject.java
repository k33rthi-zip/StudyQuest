package dataaccess;

import entity.StudyCharacter;
import usecase.purchaseavatar.PurchaseAvatarUserDataAccessInterface;

/**
 * In-memory data access for the Purchase Avatar use case.
 */
public class InMemoryPurchaseAvatarDataAccessObject
    implements PurchaseAvatarUserDataAccessInterface {

  private final InMemoryViewAccountDataAccessObject userDataAccess;

  /**
   * Constructs an InMemoryPurchaseAvatarDataAccessObject.
   *
   * @param userDataAccess the data access object that tracks the current user
   */
  public InMemoryPurchaseAvatarDataAccessObject(
      InMemoryViewAccountDataAccessObject userDataAccess) {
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
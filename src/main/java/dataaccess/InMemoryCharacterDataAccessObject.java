package dataaccess;

import entity.StudyCharacter;
import usecase.completetask.CompleteTaskCharacterDataAccessInterface;

/**
 * In-memory data access for the student's character (its coins).
 */
public class InMemoryCharacterDataAccessObject implements CompleteTaskCharacterDataAccessInterface {

  private final StudyCharacter character;

  /**
   * Constructs an InMemoryCharacterDataAccessObject.
   *
   * @param character the character whose coins this object reads and updates
   */
  public InMemoryCharacterDataAccessObject(StudyCharacter character) {
    this.character = character;
  }

  @Override
  public void addCoins(int amount) {
    character.addCoins(amount);
  }

  @Override
  public int getCoins() {
    return character.getCoins();
  }
}
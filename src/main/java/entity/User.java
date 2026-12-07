package entity;

import java.util.ArrayList;
import java.util.List;

/**
 * A StudyQuest user, with a hashed password, a character and a list of tasks.
 */
public class User {
  private String username;
  private final String passwordHash;
  private StudyCharacter character;
  private List<Task> tasks;

  /**
   * Constructs a User and hashes the given password.
   *
   * @param username  the username, which must not be blank
   * @param password  the plain-text password, which must not be null
   * @param character the user's character, which must not be null
   * @param tasks     the user's tasks, which must not be null
   * @throws IllegalArgumentException if any of the arguments is invalid
   */
  public User(String username, String password,
              StudyCharacter character, List<Task> tasks) {
    this(username, password, character, tasks, false);
  }

  private User(String username, String password,
               StudyCharacter character, List<Task> tasks,
               boolean alreadyHashed) {
    if (username == null || username.isBlank()) {
      throw new IllegalArgumentException(
          "Username cannot be null or blank.");
    }

    if (password == null) {
      throw new IllegalArgumentException(
          "Password cannot be null.");
    }

    if (character == null) {
      throw new IllegalArgumentException(
          "StudyCharacter cannot be null.");
    }

    if (tasks == null) {
      throw new IllegalArgumentException(
          "Tasks cannot be null.");
    }

    this.username = username;
    this.passwordHash = alreadyHashed
        ? password
        : PasswordHasher.hashPassword(password);
    this.character = character;
    this.tasks = tasks;
  }

  /**
   * Creates a User from a password hash that was already stored, without hashing it again.
   *
   * @param username     the username, which must not be blank
   * @param passwordHash the stored password hash
   * @param character    the user's character, which must not be null
   * @param tasks        the user's tasks, which must not be null
   * @return the user
   */
  public static User fromStoredHash(
      String username,
      String passwordHash,
      StudyCharacter character,
      List<Task> tasks) {

    return new User(
        username,
        passwordHash,
        character,
        tasks,
        true);
  }

  public String getUsername() {
    return username;
  }

  public StudyCharacter getCharacter() {
    return character;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  /**
   * Checks a password against this user's stored hash.
   *
   * @param inputPassword the password to check
   * @return true if the password matches, false otherwise
   */
  public boolean verifyPassword(String inputPassword) {
    return PasswordHasher.verifyPassword(
        inputPassword, passwordHash);
  }

  /**
   * Not implemented yet.
   *
   * @param taskId the id of the task to add
   * @throws UnsupportedOperationException always
   */
  public void addTask(String taskId) {
    throw new UnsupportedOperationException(
        "Task integration not implemented yet");
  }

  /**
   * Adds a task to this user's task list.
   *
   * @param task the task to add
   */
  public void addTask(Task task) {
    tasks.add(task);
  }

  public List<Task> getTasks() {
    return new ArrayList<>(tasks);
  }

}
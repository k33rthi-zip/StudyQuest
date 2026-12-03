package entity;

import java.util.List;

public class User {
    private String username;
    private final String passwordHash;
    private StudyCharacter character;
    private List<Task> tasks;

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
    public String getUsername() {return username;}

    public StudyCharacter getCharacter() {
        return character;    }

    public String getPasswordHash() {return passwordHash;}

    public boolean verifyPassword(String inputPassword) {
        return PasswordHasher.verifyPassword(
                inputPassword, passwordHash);
    }

    public void addTask(String taskId) {
        throw new UnsupportedOperationException(
                "Task integration not implemented yet");
    }

    public List<Task> getTasks() {
        return new java.util.ArrayList<>(tasks);
    }

    public void addTask(Task task) {
        tasks.add(task);
    }


}

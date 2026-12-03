package data_access;

import entity.User;
import entity.StudyCharacter;
import entity.Wardrobe;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import entity.Task;
import java.time.LocalDate;
import java.util.List;


public class FileUserDataAccessObjectTest {

    @TempDir
    Path tempDir;

    private User createUser(String username,
                            String password,
                            int coins) {
        return new User(
                username,
                password,
                new StudyCharacter(coins, new Wardrobe()),
                new ArrayList<>());
    }

    @Test
    void testSaveUser() throws Exception {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "testPassword123", 100);

        dao.save(user);

        assertTrue(Files.exists(filePath));
        assertTrue(dao.existsByName("student01"));

        String json = Files.readString(filePath);

        assertTrue(json.contains("student01"));
        assertTrue(json.contains("passwordHash"));
        assertFalse(json.contains("testPassword123"));
    }

    @Test
    void testLoadUser() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject originalDao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "testPassword123", 150);

        originalDao.save(user);

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        assertTrue(newDao.existsByName("student01"));

        User loadedUser = newDao.get("student01");

        assertNotNull(loadedUser);
        assertEquals("student01", loadedUser.getUsername());

        assertTrue(
                loadedUser.verifyPassword("testPassword123"));

        assertFalse(
                loadedUser.verifyPassword("wrongPassword"));

        assertEquals(
                150, loadedUser.getCharacter().getCoins());

        assertEquals(
                user.getPasswordHash(),
                loadedUser.getPasswordHash());
    }

    @Test
    void testMultipleUsers() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        dao.save(createUser(
                "student01", "password123", 100));

        dao.save(createUser(
                "student02", "password456", 200));

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        assertTrue(newDao.existsByName("student01"));
        assertTrue(newDao.existsByName("student02"));

        assertEquals(100,
                newDao.get("student01")
                        .getCharacter().getCoins());

        assertEquals(200,
                newDao.get("student02")
                        .getCharacter().getCoins());
    }

    @Test
    void testCurrentUserManagement() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "password123", 100);

        dao.save(user);

        assertNull(dao.getCurrentUser());

        dao.setCurrentUser(user);

        assertEquals(user, dao.getCurrentUser());

        dao.clearCurrentUser();

        assertNull(dao.getCurrentUser());
        assertTrue(dao.existsByName("student01"));
    }

    @Test
    void testTaskPersistence() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "password123", 100);

        Task task = new Task(
                "task001",
                "CSC236 Review",
                LocalDate.of(2026, 12, 7),
                3,
                "Review runtime analysis");

        task.markComplete();
        user.addTask(task);

        dao.save(user);

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        User loadedUser = newDao.get("student01");

        List<Task> tasks = loadedUser.getTasks();

        assertEquals(1, tasks.size());

        Task loadedTask = tasks.get(0);

        assertEquals("task001", loadedTask.getId());
        assertEquals("CSC236 Review", loadedTask.getTitle());
        assertEquals(LocalDate.of(2026, 12, 7),
                loadedTask.getDueDate());
        assertEquals(3, loadedTask.getPriority());
        assertEquals("Review runtime analysis",
                loadedTask.getNote());
        assertTrue(loadedTask.isCompleted());
    }
    @Test
    void testTaskIsolationBetweenUsers() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user1 = createUser(
                "student01", "password123", 100);

        User user2 = createUser(
                "student02", "password456", 100);

        user1.addTask(new Task(
                "task001",
                "Math Assignment",
                LocalDate.of(2026, 12, 7),
                3,
                ""));

        user2.addTask(new Task(
                "task002",
                "Java Project",
                LocalDate.of(2026, 12, 8),
                2,
                ""));

        dao.save(user1);
        dao.save(user2);

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        List<Task> user1Tasks =
                newDao.get("student01").getTasks();

        List<Task> user2Tasks =
                newDao.get("student02").getTasks();

        assertEquals(1, user1Tasks.size());
        assertEquals(1, user2Tasks.size());

        assertEquals("task001", user1Tasks.get(0).getId());
        assertEquals("task002", user2Tasks.get(0).getId());

        assertFalse(user1Tasks.get(0).isCompleted());
        assertFalse(user2Tasks.get(0).isCompleted());
    }

    @Test
    void testTaskDataAccessMethods() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user1 = createUser(
                "student01", "password123", 100);

        User user2 = createUser(
                "student02", "password456", 100);

        dao.save(user1);
        dao.save(user2);

        dao.setCurrentUser(user1);

        Task task = new Task(
                "task001",
                "Study Java",
                LocalDate.of(2026, 12, 7),
                3,
                "");

        dao.saveTask(task);

        assertEquals(1, dao.getAllTasks().size());
        assertEquals(task, dao.getTaskById("task001"));

        task.markComplete();
        dao.updateTask(task);

        dao.setCurrentUser(user2);

        assertTrue(dao.getAllTasks().isEmpty());
        assertNull(dao.getTaskById("task001"));

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        newDao.setCurrentUser(newDao.get("student01"));

        assertEquals(1, newDao.getAllTasks().size());
        assertTrue(
                newDao.getTaskById("task001").isCompleted());

        newDao.setCurrentUser(newDao.get("student02"));

        assertTrue(newDao.getAllTasks().isEmpty());
    }

    @Test
    void testCurrentAvatarPersistence() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "password123", 100);

        Wardrobe wardrobe =
                user.getCharacter().getWardrobe();

        wardrobe.equipAvatar(
                wardrobe.getAvatar("avatarB"));

        dao.save(user);

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        Wardrobe loadedWardrobe =
                newDao.get("student01")
                        .getCharacter().getWardrobe();

        assertEquals(
                "avatarB",
                loadedWardrobe.getCurrentAvatar()
                        .getAvatarName());

        assertEquals(
                3, loadedWardrobe.getPurchasedAvatars().size());

        assertTrue(
                loadedWardrobe.getUnpurchasedAvatars().isEmpty());
    }

    @Test
    void testAvatarOwnershipPersistence() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        Wardrobe wardrobe = Wardrobe.fromStoredState(
                "avatarB",
                List.of("avatarA", "avatarB"),
                List.of("avatarC"));

        User user = new User(
                "student01",
                "password123",
                new StudyCharacter(100, wardrobe),
                new ArrayList<>());

        dao.save(user);

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        Wardrobe loadedWardrobe =
                newDao.get("student01")
                        .getCharacter().getWardrobe();

        assertEquals(
                2, loadedWardrobe.getPurchasedAvatars().size());

        assertEquals(
                1, loadedWardrobe.getUnpurchasedAvatars().size());

        assertEquals(
                "avatarC",
                loadedWardrobe.getUnpurchasedAvatars()
                        .get(0).getAvatarName());

        assertNull(loadedWardrobe.getAvatar("avatarC"));

        assertEquals(
                "avatarB",
                loadedWardrobe.getCurrentAvatar()
                        .getAvatarName());
    }

    @Test
    void testTaskCompletionAndCoinsPersistence() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "password123", 100);

        dao.save(user);
        dao.setCurrentUser(user);

        Task task = new Task(
                "task001",
                "Study Java",
                LocalDate.of(2026, 12, 7),
                3,
                "");

        dao.saveTask(task);

        dao.addCoins(20);
        task.markComplete();
        dao.updateTask(task);

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        newDao.setCurrentUser(
                newDao.get("student01"));

        assertEquals(120, newDao.getCoins());

        assertTrue(
                newDao.getTaskById("task001").isCompleted());
    }

    @Test
    void testStudySessionCoinsPersistence() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "password123", 100);

        dao.save(user);
        dao.setCurrentUser(user);

        user.getCharacter().addCoins(50);

        dao.saveCurrentUser();

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        newDao.setCurrentUser(
                newDao.get("student01"));

        assertEquals(150, newDao.getCoins());
    }

    @Test
    void testEquippedAvatarAutoSaving() {
        Path filePath = tempDir.resolve("users.json");

        FileUserDataAccessObject dao =
                new FileUserDataAccessObject(filePath);

        User user = createUser(
                "student01", "password123", 100);

        dao.save(user);
        dao.setCurrentUser(user);

        Wardrobe wardrobe =
                dao.getCharacter().getWardrobe();

        wardrobe.equipAvatar(
                wardrobe.getAvatar("avatarC"));

        dao.saveCurrentUser();

        FileUserDataAccessObject newDao =
                new FileUserDataAccessObject(filePath);

        newDao.setCurrentUser(
                newDao.get("student01"));

        assertEquals(
                "avatarC",
                newDao.getCharacter()
                        .getWardrobe()
                        .getCurrentAvatar()
                        .getAvatarName());
    }
}
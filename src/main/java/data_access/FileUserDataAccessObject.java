package data_access;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import entity.User;
import entity.StudyCharacter;
import entity.Wardrobe;
import entity.Avatar;

import use_case.purchase_avatar.PurchaseAvatarUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;
import use_case.login.LoginUserDataAccessInterface;
import use_case.logout.LogoutUserDataAccessInterface;
import use_case.view_account.ViewAccountUserDataAccessInterface;
import use_case.complete_study_session
        .CompleteStudySessionUserDataAccessInterface;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.AtomicMoveNotSupportedException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import entity.Task;
import java.time.LocalDate;
import java.util.List;

import use_case.add_task.AddTaskUserDataAccessInterface;
import use_case.complete_task.CompleteTaskUserDataAccessInterface;
import use_case.sort_tasks.SortTasksUserDataAccessInterface;
import use_case.equip_avatar.EquipAvatarUserDataAccessInterface;
import use_case.complete_task.CompleteTaskCharacterDataAccessInterface;

public class FileUserDataAccessObject
        implements SignupUserDataAccessInterface,
        LoginUserDataAccessInterface,
        LogoutUserDataAccessInterface,
        ViewAccountUserDataAccessInterface,
        CompleteStudySessionUserDataAccessInterface,
        AddTaskUserDataAccessInterface,
        CompleteTaskUserDataAccessInterface,
        SortTasksUserDataAccessInterface,
        EquipAvatarUserDataAccessInterface,
        PurchaseAvatarUserDataAccessInterface,
        CompleteTaskCharacterDataAccessInterface {

    private final Map<String, User> users =
            new LinkedHashMap<>();

    private final Path filePath;

    private final Gson gson =
            new GsonBuilder().setPrettyPrinting().create();

    private User currentUser;

    public FileUserDataAccessObject(Path filePath) {
        this.filePath = filePath.toAbsolutePath();
        this.currentUser = null;
        loadUsers();
    }

    @Override
    public boolean existsByName(String username) {
        return users.containsKey(username);
    }

    @Override
    public User get(String username) {
        return users.get(username);
    }

    @Override
    public void save(User user) {
        Map<String, User> updatedUsers =
                new LinkedHashMap<>(users);

        updatedUsers.put(user.getUsername(), user);

        writeUsers(updatedUsers);

        users.put(user.getUsername(), user);
    }

    @Override
    public User getCurrentUser() {
        return currentUser;
    }

    @Override
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    @Override
    public void clearCurrentUser() {
        this.currentUser = null;
    }

    private void loadUsers() {
        if (Files.notExists(filePath)) {
            return;
        }

        try {
            String json = Files.readString(filePath);

            JsonObject root = JsonParser
                    .parseString(json).getAsJsonObject();

            JsonArray userArray =
                    root.getAsJsonArray("users");

            for (int i = 0; i < userArray.size(); i++) {
                JsonObject storedUser =
                        userArray.get(i).getAsJsonObject();

                String username = storedUser
                        .get("username").getAsString();

                String passwordHash = storedUser
                        .get("passwordHash").getAsString();

                int coins = storedUser
                        .get("coins").getAsInt();

                StudyCharacter character =
                        new StudyCharacter(
                                coins, deserializeWardrobe(storedUser));

                User user = User.fromStoredHash(
                        username,
                        passwordHash,
                        character,
                        deserializeTasks(storedUser));

                if (users.containsKey(username)) {
                    throw new IllegalStateException(
                            "Duplicate username in JSON.");
                }

                users.put(username, user);
            }

        } catch (IOException | RuntimeException exception) {
            throw new IllegalStateException(
                    "Unable to load users from JSON.",
                    exception);
        }
    }

    private void writeUsers(Map<String, User> usersToSave) {
        JsonObject root = new JsonObject();
        JsonArray userArray = new JsonArray();

        for (User user : usersToSave.values()) {
            JsonObject storedUser = new JsonObject();

            storedUser.addProperty(
                    "username", user.getUsername());

            storedUser.addProperty(
                    "passwordHash", user.getPasswordHash());

            storedUser.addProperty(
                    "coins", user.getCharacter().getCoins());

            storedUser.add(
                    "tasks", serializeTasks(user.getTasks()));

            storedUser.add(
                    "wardrobe",
                    serializeWardrobe(
                            user.getCharacter().getWardrobe()));

            userArray.add(storedUser);
        }

        root.add("users", userArray);

        Path tempPath = filePath.resolveSibling(
                filePath.getFileName() + ".tmp");

        try {
            Files.createDirectories(filePath.getParent());

            Files.writeString(
                    tempPath, gson.toJson(root));

            try {
                Files.move(
                        tempPath,
                        filePath,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(
                        tempPath,
                        filePath,
                        StandardCopyOption.REPLACE_EXISTING);
            }

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Unable to save users to JSON.",
                    exception);
        }
    }
    private JsonArray serializeTasks(List<Task> tasks) {
        JsonArray taskArray = new JsonArray();

        for (Task task : tasks) {
            JsonObject storedTask = new JsonObject();

            storedTask.addProperty("id", task.getId());
            storedTask.addProperty("title", task.getTitle());
            storedTask.addProperty(
                    "dueDate", task.getDueDate().toString());
            storedTask.addProperty("priority", task.getPriority());
            storedTask.addProperty("note", task.getNote());
            storedTask.addProperty("completed", task.isCompleted());

            taskArray.add(storedTask);
        }

        return taskArray;
    }

    private List<Task> deserializeTasks(JsonObject storedUser) {
        List<Task> tasks = new ArrayList<>();

        if (!storedUser.has("tasks")) {
            return tasks;
        }

        JsonArray taskArray =
                storedUser.getAsJsonArray("tasks");

        for (int i = 0; i < taskArray.size(); i++) {
            JsonObject storedTask =
                    taskArray.get(i).getAsJsonObject();

            Task task = new Task(
                    storedTask.get("id").getAsString(),
                    storedTask.get("title").getAsString(),
                    LocalDate.parse(
                            storedTask.get("dueDate").getAsString()),
                    storedTask.get("priority").getAsInt(),
                    storedTask.get("note").getAsString());

            if (storedTask.get("completed").getAsBoolean()) {
                task.markComplete();
            }

            tasks.add(task);
        }

        return tasks;
    }

    @Override
    public void saveTask(Task task) {
        if (currentUser == null) {
            throw new IllegalStateException(
                    "No user is logged in.");
        }

        currentUser.addTask(task);
        save(currentUser);
    }

    @Override
    public List<Task> getAllTasks() {
        if (currentUser == null) {
            return new ArrayList<>();
        }

        return currentUser.getTasks();
    }

    @Override
    public Task getTaskById(String taskId) {
        for (Task task : getAllTasks()) {
            if (task.getId().equals(taskId)) {
                return task;
            }
        }

        return null;
    }

    @Override
    public void updateTask(Task task) {
        if (currentUser == null) {
            throw new IllegalStateException(
                    "No user is logged in.");
        }

        if (getTaskById(task.getId()) != task) {
            throw new IllegalArgumentException(
                    "Task does not belong to the current user.");
        }

        save(currentUser);
    }

    private JsonObject serializeWardrobe(Wardrobe wardrobe) {
        JsonObject storedWardrobe = new JsonObject();

        storedWardrobe.addProperty(
                "currentAvatar",
                wardrobe.getCurrentAvatar().getAvatarName());

        storedWardrobe.add(
                "purchasedAvatars",
                serializeAvatarNames(
                        wardrobe.getPurchasedAvatars()));

        storedWardrobe.add(
                "unpurchasedAvatars",
                serializeAvatarNames(
                        wardrobe.getUnpurchasedAvatars()));

        return storedWardrobe;
    }

    private JsonArray serializeAvatarNames(List<Avatar> avatars) {
        JsonArray avatarArray = new JsonArray();

        for (Avatar avatar : avatars) {
            avatarArray.add(avatar.getAvatarName());
        }

        return avatarArray;
    }

    private Wardrobe deserializeWardrobe(JsonObject storedUser) {
        if (!storedUser.has("wardrobe")) {
            return new Wardrobe();
        }

        JsonObject storedWardrobe =
                storedUser.getAsJsonObject("wardrobe");

        String currentAvatarName =
                storedWardrobe.get("currentAvatar").getAsString();

        List<String> purchasedNames = deserializeAvatarNames(
                storedWardrobe.getAsJsonArray("purchasedAvatars"));

        List<String> unpurchasedNames = deserializeAvatarNames(
                storedWardrobe.getAsJsonArray("unpurchasedAvatars"));

        return Wardrobe.fromStoredState(
                purchasedNames,
                unpurchasedNames);
    }

    private List<String> deserializeAvatarNames(
            JsonArray avatarArray) {

        List<String> avatarNames = new ArrayList<>();

        for (int i = 0; i < avatarArray.size(); i++) {
            avatarNames.add(
                    avatarArray.get(i).getAsString());
        }

        return avatarNames;
    }

    @Override
    public StudyCharacter getCharacter() {
        if (currentUser == null) {
            return null;
        }

        return currentUser.getCharacter();
    }

    @Override
    public void addCoins(int amount) {
        if (currentUser == null) {
            throw new IllegalStateException(
                    "No user is logged in.");
        }

        currentUser.getCharacter().addCoins(amount);
    }

    @Override
    public int getCoins() {
        if (currentUser == null) {
            throw new IllegalStateException(
                    "No user is logged in.");
        }

        return currentUser.getCharacter().getCoins();
    }

    @Override
    public void saveCurrentUser() {
        if (currentUser == null) {
            throw new IllegalStateException(
                    "No user is logged in.");
        }

        save(currentUser);
    }

}
package data_access;

import entity.User;
import use_case.view_account.ViewAccountUserDataAccessInterface;
import use_case.complete_study_session
        .CompleteStudySessionUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;

import java.util.HashMap;
import java.util.Map;
import use_case.login.LoginUserDataAccessInterface;
import use_case.logout.LogoutUserDataAccessInterface;

public class InMemoryViewAccountDataAccessObject
        implements ViewAccountUserDataAccessInterface,
        CompleteStudySessionUserDataAccessInterface,
        SignupUserDataAccessInterface,
        LoginUserDataAccessInterface,
        LogoutUserDataAccessInterface{

    private final Map<String, User> users = new HashMap<>();

    private User currentUser;

    public InMemoryViewAccountDataAccessObject(User currentUser) {
        this.currentUser = currentUser;

        if (currentUser != null) {
            users.put(currentUser.getUsername(), currentUser);
        }
    }

    @Override
    public User getCurrentUser() {
        return currentUser;
    }

    @Override
    public boolean existsByName(String username) {
        return users.containsKey(username);
    }

    @Override
    public void save(User user) {
        users.put(user.getUsername(), user);
    }

    @Override
    public User get(String username) {
        return users.get(username);
    }

    @Override
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    @Override
    public void clearCurrentUser() { this.currentUser = null;
    }
}

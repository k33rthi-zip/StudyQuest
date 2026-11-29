package use_case.login;

import entity.User;

public class LoginInteractor implements LoginInputBoundary {

    private final LoginUserDataAccessInterface userDataAccessObject;
    private final LoginOutputBoundary presenter;

    public LoginInteractor(
            LoginUserDataAccessInterface userDataAccessObject,
            LoginOutputBoundary presenter) {

        this.userDataAccessObject = userDataAccessObject;
        this.presenter = presenter;
    }

    @Override
    public void execute(LoginInputData loginInputData) {

        String username = loginInputData.getUsername();
        String password = loginInputData.getPassword();

        if (username == null || username.isBlank()) {
            presenter.prepareFailView("Username cannot be empty.");
            return;
        }

        if (password == null || password.isBlank()) {
            presenter.prepareFailView("Password cannot be empty.");
            return;
        }

        if (!userDataAccessObject.existsByName(username)) {
            presenter.prepareFailView("Invalid username or password.");
            return;
        }

        User user = userDataAccessObject.get(username);

        if (!user.verifyPassword(password)) {
            presenter.prepareFailView("Invalid username or password.");
            return;
        }

        userDataAccessObject.setCurrentUser(user);

        LoginOutputData outputData =
                new LoginOutputData(user.getUsername());

        presenter.prepareSuccessView(outputData);
    }
}

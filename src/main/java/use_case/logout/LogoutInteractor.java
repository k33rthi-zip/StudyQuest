package use_case.logout;

public class LogoutInteractor implements LogoutInputBoundary {

    private final LogoutUserDataAccessInterface userDataAccessObject;
    private final LogoutOutputBoundary presenter;

    public LogoutInteractor(
            LogoutUserDataAccessInterface userDataAccessObject,
            LogoutOutputBoundary presenter) {

        this.userDataAccessObject = userDataAccessObject;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        userDataAccessObject.clearCurrentUser();
        presenter.prepareSuccessView();
    }
}

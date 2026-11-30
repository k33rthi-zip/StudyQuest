package interface_adapter.logout;

import use_case.logout.LogoutOutputBoundary;

public class LogoutPresenter implements LogoutOutputBoundary {

    private final Runnable logoutSuccessAction;

    public LogoutPresenter(Runnable logoutSuccessAction) {
        this.logoutSuccessAction = logoutSuccessAction;
    }

    @Override
    public void prepareSuccessView() {
        logoutSuccessAction.run();
    }
}

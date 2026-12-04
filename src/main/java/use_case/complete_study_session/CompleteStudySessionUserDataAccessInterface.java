package use_case.complete_study_session;

import entity.User;

public interface CompleteStudySessionUserDataAccessInterface {

    User getCurrentUser();

    default void saveCurrentUser() {
        // In-memory implementations do not require file saving.
    }
}
package use_case.stop_study_music;

public interface StopStudyMusicOutputBoundary {

    void prepareSuccessView(
            StopStudyMusicOutputData outputData);

    void prepareFailView(String error);
}
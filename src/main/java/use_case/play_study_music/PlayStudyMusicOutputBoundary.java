package use_case.play_study_music;

public interface PlayStudyMusicOutputBoundary {

    void prepareSuccessView(
            PlayStudyMusicOutputData outputData);

    void prepareFailView(String error);
}
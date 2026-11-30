package interface_adapter.stop_study_music;

import use_case.stop_study_music.StopStudyMusicInputBoundary;
import use_case.stop_study_music.StopStudyMusicInputData;

public class StopStudyMusicController {

    private final StopStudyMusicInputBoundary interactor;

    public StopStudyMusicController(
            StopStudyMusicInputBoundary interactor) {

        this.interactor = interactor;
    }

    public void execute(String username) {

        StopStudyMusicInputData inputData =
                new StopStudyMusicInputData(username);

        interactor.execute(inputData);
    }
}
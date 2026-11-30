package interface_adapter.play_study_music;

import use_case.play_study_music.PlayStudyMusicInputBoundary;
import use_case.play_study_music.PlayStudyMusicInputData;

public class PlayStudyMusicController {

    private final PlayStudyMusicInputBoundary interactor;

    public PlayStudyMusicController(
            PlayStudyMusicInputBoundary interactor) {

        this.interactor = interactor;
    }

    public void execute(String username) {

        PlayStudyMusicInputData inputData =
                new PlayStudyMusicInputData(username);

        interactor.execute(inputData);
    }
}
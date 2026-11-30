package use_case.stop_study_music;

public class StopStudyMusicOutputData {

    private final boolean musicPlaying;

    public StopStudyMusicOutputData(boolean musicPlaying) {
        this.musicPlaying = musicPlaying;
    }

    public boolean isMusicPlaying() {
        return musicPlaying;
    }
}
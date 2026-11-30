package use_case.play_study_music;

public class PlayStudyMusicOutputData {

    private final boolean musicPlaying;

    public PlayStudyMusicOutputData(boolean musicPlaying) {
        this.musicPlaying = musicPlaying;
    }

    public boolean isMusicPlaying() {
        return musicPlaying;
    }
}
package use_case.play_study_music;

import java.io.IOException;

public interface PlayStudyMusicDataAccessInterface {

    boolean isConnected(String username);

    void playPlaylist(String username, String playlistUri)
            throws IOException, InterruptedException;
}
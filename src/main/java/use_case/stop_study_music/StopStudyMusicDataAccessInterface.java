package use_case.stop_study_music;

import java.io.IOException;

public interface StopStudyMusicDataAccessInterface {

    boolean isConnected(String username);

    void pausePlayback(String username)
            throws IOException, InterruptedException;
}
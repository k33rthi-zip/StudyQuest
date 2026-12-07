package usecase.stopstudymusic;

import java.io.IOException;

/**
 * Data access interface for the Stop Study Music use case.
 */
public interface StopStudyMusicDataAccessInterface {

  /**
   * Checks whether the given user has connected their music account.
   *
   * @param username the username to check
   * @return true if the user is connected, false otherwise
   */
  boolean isConnected(String username);

  /**
   * Pauses playback for the given user.
   *
   * @param username the user whose playback will be paused
   * @throws IOException if the request to the music service fails
   * @throws InterruptedException if the request is interrupted
   */
  void pausePlayback(String username)
      throws IOException, InterruptedException;
}
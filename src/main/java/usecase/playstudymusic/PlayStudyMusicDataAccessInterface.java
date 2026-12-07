package usecase.playstudymusic;

import java.io.IOException;

/**
 * Data access interface for the Play Study Music use case.
 */
public interface PlayStudyMusicDataAccessInterface {

  /**
   * Checks whether the given user has connected their music account.
   *
   * @param username the username to check
   * @return true if the user is connected, false otherwise
   */
  boolean isConnected(String username);

  /**
   * Starts playing the given playlist for the given user.
   *
   * @param username the user whose account will play the playlist
   * @param playlistUri the URI of the playlist to play
   * @throws IOException if the request to the music service fails
   * @throws InterruptedException if the request is interrupted
   */
  void playPlaylist(String username, String playlistUri)
      throws IOException, InterruptedException;
}
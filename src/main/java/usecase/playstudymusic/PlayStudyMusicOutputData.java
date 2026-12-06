package usecase.playstudymusic;

/**
 * Output data for the Play Study Music use case.
 */
public class PlayStudyMusicOutputData {

  private final boolean musicPlaying;

  /**
   * Constructs a PlayStudyMusicOutputData.
   *
   * @param musicPlaying whether the study music is now playing
   */
  public PlayStudyMusicOutputData(boolean musicPlaying) {
    this.musicPlaying = musicPlaying;
  }

  public boolean isMusicPlaying() {
    return musicPlaying;
  }
}
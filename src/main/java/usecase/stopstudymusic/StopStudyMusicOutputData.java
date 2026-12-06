package usecase.stopstudymusic;

/**
 * Output data for the Stop Study Music use case.
 */
public class StopStudyMusicOutputData {

  private final boolean musicPlaying;

  /**
   * Constructs a StopStudyMusicOutputData.
   *
   * @param musicPlaying whether the study music is still playing
   */
  public StopStudyMusicOutputData(boolean musicPlaying) {
    this.musicPlaying = musicPlaying;
  }

  public boolean isMusicPlaying() {
    return musicPlaying;
  }
}
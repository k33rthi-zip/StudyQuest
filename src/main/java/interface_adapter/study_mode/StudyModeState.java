
package interface_adapter.study_mode;
import java.time.Instant;


public class StudyModeState {

    private int selectedMinutes = 25;
    private String error = null;
    private Instant endTime;
    private int coins;
    private boolean musicPlaying = false;
    private boolean musicRequestPending = false;

    private boolean sessionActive = false;
    private long remainingSeconds = 0;
    private String completionMessage;
    private String quitMessage;
    private boolean spotifyConnected = false;

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }
    public int getSelectedMinutes() {
        return selectedMinutes;
    }

    public void setSelectedMinutes(int selectedMinutes) {
        this.selectedMinutes = selectedMinutes;
    }

    public String getError() {
        return error;
    }
    public Instant getEndTime() {
        return endTime;
    }

    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }
    public void setError(String error) {
        this.error = error;
    }

    public boolean isSessionActive() {
        return sessionActive;
    }

    public void setSessionActive(boolean sessionActive) {
        this.sessionActive = sessionActive;
    }

    public long getRemainingSeconds() {
        return remainingSeconds;
    }

    public void setRemainingSeconds(long remainingSeconds) {
        this.remainingSeconds = remainingSeconds;
    }
    public String getCompletionMessage() {
        return completionMessage;
    }

    public void setCompletionMessage(String completionMessage) {
        this.completionMessage = completionMessage;
    }
    public String getQuitMessage() {
        return quitMessage;
    }

    public void setQuitMessage(String quitMessage) {
        this.quitMessage = quitMessage;
    }
    public boolean isMusicPlaying() {
        return musicPlaying;
    }

    public void setMusicPlaying(boolean musicPlaying) {
        this.musicPlaying = musicPlaying;
    }

    public boolean isMusicRequestPending() {
        return musicRequestPending;
    }

    public void setMusicRequestPending(boolean musicRequestPending) {
        this.musicRequestPending = musicRequestPending;
    }
    public boolean isSpotifyConnected() {
        return spotifyConnected;
    }

    public void setSpotifyConnected(boolean spotifyConnected) {
        this.spotifyConnected = spotifyConnected;
    }
}

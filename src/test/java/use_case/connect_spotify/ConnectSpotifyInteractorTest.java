package use_case.connect_spotify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class ConnectSpotifyInteractorTest {

    private FakeSpotifyDataAccessObject spotifyDAO;
    private FakePresenter presenter;
    private ConnectSpotifyInteractor interactor;

    @BeforeEach
    void setUp() {
        spotifyDAO = new FakeSpotifyDataAccessObject();
        presenter = new FakePresenter();

        interactor = new ConnectSpotifyInteractor(
                spotifyDAO, presenter);
    }

    // Test 1: Successfully connect Spotify.
    @Test
    void testSuccessfulConnection() {

        interactor.execute(
                new ConnectSpotifyInputData("student01"));

        assertSuccess("student01", true);

        assertTrue(spotifyDAO.isConnected("student01"));
        assertEquals(1, spotifyDAO.connectCalls);
    }

    // Test 2: Do not reconnect an already connected user.
    @Test
    void testAlreadyConnected() {

        spotifyDAO.connectedUsers.add("student01");

        interactor.execute(
                new ConnectSpotifyInputData("student01"));

        assertSuccess("student01", true);

        assertEquals(0, spotifyDAO.connectCalls);
    }

    // Test 3: Reject a null username.
    @Test
    void testNullUsername() {

        interactor.execute(
                new ConnectSpotifyInputData(null));

        assertFailure(null, "You must be logged in.");

        assertEquals(0, spotifyDAO.connectCalls);
    }

    // Test 4: Reject a blank username.
    @Test
    void testBlankUsername() {

        interactor.execute(
                new ConnectSpotifyInputData("   "));

        assertFailure("   ", "You must be logged in.");

        assertEquals(0, spotifyDAO.connectCalls);
    }

    // Test 5: Handle authorization failure.
    @Test
    void testAuthorizationFailure() {

        spotifyDAO.connectionException =
                new Exception("Authorization failed.");

        interactor.execute(
                new ConnectSpotifyInputData("student01"));

        assertFailure(
                "student01",
                "Unable to connect Spotify. Please try again.");

        assertFalse(spotifyDAO.isConnected("student01"));
        assertEquals(1, spotifyDAO.connectCalls);
    }

    // Test 6: Authorization returns without a connection.
    @Test
    void testIncompleteConnection() {

        spotifyDAO.connectionSucceeds = false;

        interactor.execute(
                new ConnectSpotifyInputData("student01"));

        assertFailure(
                "student01",
                "Spotify connection was not completed.");

        assertFalse(spotifyDAO.isConnected("student01"));
        assertEquals(1, spotifyDAO.connectCalls);
    }

    // Test 7: Handle interruption during authorization.
    @Test
    void testInterruptedConnection() {

        spotifyDAO.connectionException =
                new InterruptedException();

        try {
            interactor.execute(
                    new ConnectSpotifyInputData("student01"));

            assertFailure(
                    "student01",
                    "Spotify connection was interrupted.");

            assertTrue(Thread.currentThread().isInterrupted());

            assertFalse(
                    spotifyDAO.isConnected("student01"));

        } finally {
            // Clear the interrupt flag for other tests.
            Thread.interrupted();
        }
    }

    // Test 8: Refresh an existing connection.
    @Test
    void testRefreshConnectedUser() {

        spotifyDAO.connectedUsers.add("student01");

        interactor.refreshConnectionStatus(
                new ConnectSpotifyInputData("student01"));

        assertSuccess("student01", true);

        assertEquals(0, spotifyDAO.connectCalls);
    }

    // Test 9: Refresh a disconnected user.
    @Test
    void testRefreshDisconnectedUser() {

        interactor.refreshConnectionStatus(
                new ConnectSpotifyInputData("student01"));

        assertSuccess("student01", false);

        assertEquals(0, spotifyDAO.connectCalls);
    }

    // Test 10: Reject refresh without a valid username.
    @Test
    void testRefreshWithoutUsername() {

        interactor.refreshConnectionStatus(
                new ConnectSpotifyInputData(null));

        assertFailure(null, "You must be logged in.");

        assertEquals(0, spotifyDAO.connectCalls);
    }

    // Test 11: Isolate connections between users.
    @Test
    void testMultipleAccountIsolation() {

        interactor.execute(
                new ConnectSpotifyInputData("student01"));

        assertSuccess("student01", true);

        interactor.refreshConnectionStatus(
                new ConnectSpotifyInputData("student02"));

        assertSuccess("student02", false);

        assertFalse(
                spotifyDAO.isConnected("student02"));

        interactor.execute(
                new ConnectSpotifyInputData("student02"));

        assertSuccess("student02", true);

        interactor.refreshConnectionStatus(
                new ConnectSpotifyInputData("student01"));

        assertSuccess("student01", true);

        assertTrue(spotifyDAO.isConnected("student01"));
        assertTrue(spotifyDAO.isConnected("student02"));

        assertEquals(2, spotifyDAO.connectCalls);
    }

    // Helper methods for checking presenter results.

    private void assertSuccess(
            String username, boolean connected) {

        assertNotNull(presenter.outputData);

        assertEquals(
                username,
                presenter.outputData.getUsername());

        assertEquals(
                connected,
                presenter.outputData.isConnected());

        assertNull(presenter.errorMessage);
    }

    private void assertFailure(
            String username, String errorMessage) {

        assertNull(presenter.outputData);

        assertEquals(username, presenter.failedUsername);

        assertEquals(errorMessage, presenter.errorMessage);
    }

    // Fake Spotify DAO.

    private static class FakeSpotifyDataAccessObject
            implements ConnectSpotifyDataAccessInterface {

        private final Set<String> connectedUsers =
                new HashSet<>();

        private int connectCalls = 0;

        private boolean connectionSucceeds = true;

        private Exception connectionException;

        @Override
        public void connectSpotify(String username)
                throws Exception {

            connectCalls++;

            if (connectionException != null) {
                throw connectionException;
            }

            if (connectionSucceeds) {
                connectedUsers.add(username);
            }
        }

        @Override
        public boolean isConnected(String username) {

            return connectedUsers.contains(username);
        }
    }

    // Fake Presenter.

    private static class FakePresenter
            implements ConnectSpotifyOutputBoundary {

        private ConnectSpotifyOutputData outputData;

        private String failedUsername;

        private String errorMessage;

        @Override
        public void prepareSuccessView(
                ConnectSpotifyOutputData outputData) {

            this.outputData = outputData;
            this.failedUsername = null;
            this.errorMessage = null;
        }

        @Override
        public void prepareFailView(
                String username, String errorMessage) {

            this.outputData = null;
            this.failedUsername = username;
            this.errorMessage = errorMessage;
        }
    }
}
package interface_adapter.connect_spotify;

import java.util.concurrent.Executor;

import use_case.connect_spotify.ConnectSpotifyOutputBoundary;
import use_case.connect_spotify.ConnectSpotifyOutputData;

public class ConnectSpotifyPresenter
        implements ConnectSpotifyOutputBoundary {

    private final ConnectSpotifyViewModel viewModel;
    private final Executor uiExecutor;

    public ConnectSpotifyPresenter(
            ConnectSpotifyViewModel viewModel,
            Executor uiExecutor) {

        this.viewModel = viewModel;
        this.uiExecutor = uiExecutor;
    }

    @Override
    public void prepareSuccessView(
            ConnectSpotifyOutputData outputData) {

        ConnectSpotifyState state =
                new ConnectSpotifyState(
                        outputData.getUsername(),
                        outputData.isConnected(),
                        "");

        updateState(state);
    }

    @Override
    public void prepareFailView(
            String username, String errorMessage) {

        ConnectSpotifyState state =
                new ConnectSpotifyState(
                        username,
                        false,
                        errorMessage);

        updateState(state);
    }

    private void updateState(ConnectSpotifyState state) {

        uiExecutor.execute(() -> {

            viewModel.setState(state);
            viewModel.firePropertyChanged();
        });
    }
}
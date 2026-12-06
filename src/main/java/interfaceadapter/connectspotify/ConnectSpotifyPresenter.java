package interfaceadapter.connectspotify;

import java.util.concurrent.Executor;
import usecase.connectspotify.ConnectSpotifyOutputBoundary;
import usecase.connectspotify.ConnectSpotifyOutputData;

/**
 * The Presenter for the Connect Spotify Use Case.
 */
public class ConnectSpotifyPresenter
    implements ConnectSpotifyOutputBoundary {

  private final ConnectSpotifyViewModel viewModel;
  private final Executor uiExecutor;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Connect Spotify screen
   * @param uiExecutor the executor that runs view updates on the UI thread
   */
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
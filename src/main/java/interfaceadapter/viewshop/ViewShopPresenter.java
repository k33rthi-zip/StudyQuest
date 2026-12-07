package interfaceadapter.viewshop;

import usecase.viewshop.ViewShopOutputBoundary;
import usecase.viewshop.ViewShopOutputData;

/**
 * The Presenter for the View Shop Use Case.
 */
public class ViewShopPresenter implements ViewShopOutputBoundary {

  private final ShopViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Shop screen
   */
  public ViewShopPresenter(ShopViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(ViewShopOutputData outputData) {
    ShopState state = viewModel.getState();

    state.setCurrentAvatar(outputData.getCurrentAvatar());
    state.setPurchasedAvatars(outputData.getPurchasedAvatars());
    state.setUnpurchasedAvatars(outputData.getUnpurchasedAvatars());
    state.setError("");

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    ShopState state = viewModel.getState();
    state.setError(errorMessage);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}
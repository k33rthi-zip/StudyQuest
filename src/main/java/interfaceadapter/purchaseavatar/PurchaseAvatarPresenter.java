package interfaceadapter.purchaseavatar;

import interfaceadapter.viewshop.ShopState;
import interfaceadapter.viewshop.ShopViewModel;
import usecase.purchaseavatar.PurchaseAvatarOutputBoundary;
import usecase.purchaseavatar.PurchaseAvatarOutputData;

/**
 * The Presenter for the Purchase Avatar Use Case.
 */
public class PurchaseAvatarPresenter implements PurchaseAvatarOutputBoundary {

  private final ShopViewModel shopViewModel;

  /**
   * Creates the presenter.
   *
   * @param shopViewModel the view model of the Shop screen
   */
  public PurchaseAvatarPresenter(ShopViewModel shopViewModel) {
    this.shopViewModel = shopViewModel;
  }

  @Override
  public void prepareSuccessView(PurchaseAvatarOutputData outputData) {

    ShopState state = shopViewModel.getState();

    state.setPurchasedAvatars(outputData.getPurchasedAvatars());
    state.setUnpurchasedAvatars(outputData.getUnpurchasedAvatars());
    state.setCoins(outputData.getCoins());


    shopViewModel.setState(state);

    shopViewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    ShopState state = shopViewModel.getState();
    state.setError(errorMessage);

    shopViewModel.setState(state);
    shopViewModel.firePropertyChanged();
  }
}
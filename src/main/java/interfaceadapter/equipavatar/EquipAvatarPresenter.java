package interfaceadapter.equipavatar;

import interfaceadapter.viewshop.ShopState;
import interfaceadapter.viewshop.ShopViewModel;
import usecase.equipavatar.EquipAvatarOutputBoundary;
import usecase.equipavatar.EquipAvatarOutputData;

/**
 * The Presenter for the Equip Avatar Use Case.
 */
public class EquipAvatarPresenter implements EquipAvatarOutputBoundary {

  private final ShopViewModel shopViewModel;

  /**
   * Creates the presenter.
   *
   * @param shopViewModel the view model of the Shop screen
   */
  public EquipAvatarPresenter(ShopViewModel shopViewModel) {
    this.shopViewModel = shopViewModel;
  }

  @Override
  public void prepareSuccessView(EquipAvatarOutputData outputData) {

    ShopState state = shopViewModel.getState();

    state.setCurrentAvatar(outputData.getCurrentAvatar());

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
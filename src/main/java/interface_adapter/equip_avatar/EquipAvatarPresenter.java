package interface_adapter.equip_avatar;

import interface_adapter.view_shop.ShopState;
import interface_adapter.view_shop.ShopViewModel;
import use_case.equip_avatar.EquipAvatarOutputBoundary;
import use_case.equip_avatar.EquipAvatarOutputData;

import javax.swing.JOptionPane;

public class EquipAvatarPresenter implements EquipAvatarOutputBoundary {

    private final ShopViewModel shopViewModel;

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

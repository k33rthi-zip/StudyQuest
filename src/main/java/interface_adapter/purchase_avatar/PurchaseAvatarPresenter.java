package interface_adapter.purchase_avatar;

import interface_adapter.view_shop.ShopState;
import interface_adapter.view_shop.ShopViewModel;
import use_case.purchase_avatar.PurchaseAvatarOutputBoundary;
import use_case.purchase_avatar.PurchaseAvatarOutputData;

public class PurchaseAvatarPresenter implements PurchaseAvatarOutputBoundary {

    private final ShopViewModel shopViewModel;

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

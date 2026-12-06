package interface_adapter.view_shop;

import use_case.view_shop.ViewShopOutputBoundary;
import use_case.view_shop.ViewShopOutputData;

public class ViewShopPresenter implements ViewShopOutputBoundary {

    private final ShopViewModel viewModel;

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

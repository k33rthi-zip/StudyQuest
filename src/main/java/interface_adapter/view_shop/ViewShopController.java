package interface_adapter.view_shop;

import use_case.view_shop.ViewShopInputBoundary;

public class ViewShopController {

    private final ViewShopInputBoundary interactor;

    public ViewShopController(ViewShopInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute() {
        interactor.execute();
    }
}

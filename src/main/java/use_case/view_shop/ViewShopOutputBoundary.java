package use_case.view_shop;

public interface ViewShopOutputBoundary {
    void prepareSuccessView(ViewShopOutputData outputData);

    void prepareFailView(String errorMessage);
}

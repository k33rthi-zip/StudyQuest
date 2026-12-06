package usecase.viewshop;

/**
 * Output boundary for the View Shop use case.
 */
public interface ViewShopOutputBoundary {

  /**
   * Prepares the success view for the View Shop use case.
   *
   * @param outputData the output data containing the shop's avatars
   */
  void prepareSuccessView(ViewShopOutputData outputData);

  /**
   * Prepares the failure view for the View Shop use case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}
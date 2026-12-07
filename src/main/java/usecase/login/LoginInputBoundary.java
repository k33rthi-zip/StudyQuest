package usecase.login;

/**
 * Input boundary for the Login use case.
 */
public interface LoginInputBoundary {

  /**
   * Executes the Login use case.
   *
   * @param loginInputData the input data for the use case
   */
  void execute(LoginInputData loginInputData);
}
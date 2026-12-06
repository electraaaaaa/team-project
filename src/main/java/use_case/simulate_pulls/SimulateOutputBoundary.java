package use_case.simulate_pulls;

/** The output boundary for the Simulate Use Case. */
public interface SimulateOutputBoundary {
  /**
   * Prepare success view.
   *
   * @param simulateOutputData the simulate output data
   */
  void prepareSuccessView(SimulateOutputData simulateOutputData);

  /**
   * Prepare fail view.
   *
   * @param errormesage the errormesage
   */
  void prepareFailView(String errormesage);
}

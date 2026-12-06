package use_case.simulate_pulls;

/** The input boundary for the Simulate Use Case. */
public interface SimulateInputBoundary {
  /**
   * Execute.
   *
   * @param simulateInputData the simulate input data
   */
  void execute(SimulateInputData simulateInputData);
}

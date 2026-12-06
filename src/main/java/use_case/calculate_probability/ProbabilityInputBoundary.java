package use_case.calculate_probability;

/** The interface Probability input boundary. */
public interface ProbabilityInputBoundary {
  /**
   * Executes the calculate probability use case.
   *
   * @param probabilityInputData the input data
   */
  void execute(ProbabilityInputData probabilityInputData);
}

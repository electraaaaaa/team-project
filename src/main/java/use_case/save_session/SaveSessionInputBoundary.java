package use_case.save_session;

/** The interface Save session input boundary. */
public interface SaveSessionInputBoundary {
  /**
   * Execute.
   *
   * @param inputData the input data
   */
  void execute(SaveSessionInputData inputData);
}

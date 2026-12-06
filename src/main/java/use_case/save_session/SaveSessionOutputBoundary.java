package use_case.save_session;

/** The interface Save session output boundary. */
public interface SaveSessionOutputBoundary {
  /** Prepare success view. */
  void prepareSuccessView();

  /**
   * Prepare fail view.
   *
   * @param message the message
   */
  void prepareFailView(String message);
}

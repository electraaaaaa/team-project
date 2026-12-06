package use_case.load_session;

/** The interface Load session output boundary. */
public interface LoadSessionOutputBoundary {
  /**
   * Prepare success view.
   *
   * @param outputData the output data
   */
  void prepareSuccessView(LoadSessionOutputData outputData);

  /** Prepare no saved data view. */
  void prepareNoSavedDataView(); // first run: leave the defaults alone

  /**
   * Prepare fail view.
   *
   * @param message the message
   */
  void prepareFailView(String message);
}

package interface_adapter.load_session;

import use_case.load_session.LoadSessionInputBoundary;

/** Controller for the Load Session use case. */
public class LoadSessionController {

  private final LoadSessionInputBoundary loadSessionInteractor;

  /**
   * Instantiates a new Load session controller.
   *
   * @param loadSessionInteractor the load session interactor
   */
  public LoadSessionController(LoadSessionInputBoundary loadSessionInteractor) {
    this.loadSessionInteractor = loadSessionInteractor;
  }

  /** Execute. */
  public void execute() {
    loadSessionInteractor.execute();
  }
}

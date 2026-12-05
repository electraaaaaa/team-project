package interface_adapter.load_session;

import use_case.load_session.LoadSessionInputBoundary;

/**
 * Controller for the Load Session use case.
 */
public class LoadSessionController {

    private final LoadSessionInputBoundary loadSessionInteractor;

    public LoadSessionController(LoadSessionInputBoundary loadSessionInteractor) {
        this.loadSessionInteractor = loadSessionInteractor;
    }

    public void execute() {
        loadSessionInteractor.execute();
    }
}

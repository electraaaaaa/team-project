package interface_adapter.save_session;

import use_case.save_session.SaveSessionOutputBoundary;

/**
 * Presenter for the Save Session use case. Saving happens automatically in the background,
 * so there is nothing to show on success and failures are only logged.
 */
public class SaveSessionPresenter implements SaveSessionOutputBoundary {

    @Override
    public void prepareSuccessView() {
        // Nothing to display.
    }

    @Override
    public void prepareFailView(String errorMessage) {
        System.err.println(errorMessage);
    }
}

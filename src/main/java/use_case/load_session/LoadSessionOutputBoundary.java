package use_case.load_session;

public interface LoadSessionOutputBoundary {
    void prepareSuccessView(LoadSessionOutputData outputData);
    void prepareNoSavedDataView();         // first run: leave the defaults alone
    void prepareFailView(String message);
}

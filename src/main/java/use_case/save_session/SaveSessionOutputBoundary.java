package use_case.save_session;

public interface SaveSessionOutputBoundary {
    void prepareSuccessView();
    void prepareFailView(String message);
}

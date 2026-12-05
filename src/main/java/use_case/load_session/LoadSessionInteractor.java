package use_case.load_session;

import use_case.session.SessionSnapshot;
import use_case.session.SessionStorageException;

import java.util.Optional;

public class LoadSessionInteractor implements LoadSessionInputBoundary{
    private final LoadSessionDataAccessInterface dao;
    private final LoadSessionOutputBoundary presenter;

    public LoadSessionInteractor(LoadSessionDataAccessInterface dao, LoadSessionOutputBoundary presenter) {
        this.dao = dao;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        try {
            Optional<SessionSnapshot> snapshot = dao.load();
            if (snapshot.isPresent()) {
                presenter.prepareSuccessView(new LoadSessionOutputData(snapshot.get()));
            } else {
                presenter.prepareNoSavedDataView();
            }
        } catch (SessionStorageException e) {
            presenter.prepareFailView("Saved data could not be read: " + e.getMessage());
        }
    }
}

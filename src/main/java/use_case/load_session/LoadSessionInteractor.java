package use_case.load_session;

import entity.Collectable;
import entity.CollectableFactory;
import use_case.session.PullHistorySnapshot;
import use_case.session.SessionSnapshot;
import use_case.session.SessionStorageException;

import java.util.*;

public class LoadSessionInteractor implements LoadSessionInputBoundary{
    private final LoadSessionDataAccessInterface dao;
    private final LoadSessionOutputBoundary presenter;
    private final CollectableFactory collectableFactory;

    public LoadSessionInteractor(LoadSessionDataAccessInterface dao, LoadSessionOutputBoundary presenter, CollectableFactory collectableFactory) {
        this.dao = dao;
        this.presenter = presenter;
        this.collectableFactory = collectableFactory;
    }

    @Override
    public void execute() {
        try {
            Optional<SessionSnapshot> snapshot = dao.load();
            if (snapshot.isPresent()) {
                presenter.prepareSuccessView(new LoadSessionOutputData(snapshot.get(), buildPulls(snapshot.get())));
            } else {
                presenter.prepareNoSavedDataView();
            }
        } catch (SessionStorageException e) {
            presenter.prepareFailView("Saved data could not be read: " + e.getMessage());
        }
    }
    private Map<String, Map<String, List<Collectable>>> buildPulls(SessionSnapshot snapshot) {
        final Map<String, Map<String, List<Collectable>>> result = new HashMap<>();
        final PullHistorySnapshot history = snapshot.getPullHistory();
        if (history == null || history.getGames() == null) {
            return result;
        }
        for (PullHistorySnapshot.GameHistorySnapshot game : history.getGames()) {
            final Map<String, List<Collectable>> byBanner = new HashMap<>();
            if (game.getBanners() != null) {
                for (PullHistorySnapshot.BannerSnapshot banner : game.getBanners()) {
                    final List<Collectable> pulls = new ArrayList<>();
                    if (banner.getPulls() != null) {
                        for (PullHistorySnapshot.PullSnapshot pull : banner.getPulls()) {
                            pulls.add(collectableFactory.create(
                                    pull.getName(), pull.getType(), pull.getRarity()));
                        }
                    }
                    byBanner.put(banner.getType(), pulls);
                }
            }
            result.put(game.getGameName(), byBanner);
        }
        return result;
    }
}

package use_case.load_session;

import entity.Collectable;
import use_case.session.SessionSnapshot;

import java.util.*;

public class LoadSessionOutputData {
    private final SessionSnapshot snapshot;
    private final Map<String, Map<String, List<Collectable>>> pulls;
    public LoadSessionOutputData(SessionSnapshot snapshot, Map<String, Map<String, List<Collectable>>> pulls) {
        this.snapshot = snapshot;
        this.pulls = pulls;
    }

    public SessionSnapshot getSnapshot() { return snapshot; }
    public List<Collectable> getPulls(String gameName, String bannerType) {
        final Map<String, List<Collectable>> byBanner = pulls.get(gameName);
        if (byBanner == null || byBanner.get(bannerType) == null) {
            return Collections.emptyList();
        }
        return byBanner.get(bannerType);
    }
}

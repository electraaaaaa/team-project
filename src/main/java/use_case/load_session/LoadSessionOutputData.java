package use_case.load_session;

import entity.Collectable;
import java.util.*;
import use_case.session.SessionSnapshot;

/** The type Load session output data. */
public class LoadSessionOutputData {
  private final SessionSnapshot snapshot;
  private final Map<String, Map<String, List<Collectable>>> pulls;

  /**
   * Instantiates a new Load session output data.
   *
   * @param snapshot the snapshot
   * @param pulls the pulls
   */
  public LoadSessionOutputData(
      SessionSnapshot snapshot, Map<String, Map<String, List<Collectable>>> pulls) {
    this.snapshot = snapshot;
    this.pulls = pulls;
  }

  /**
   * Gets snapshot.
   *
   * @return the snapshot
   */
  public SessionSnapshot getSnapshot() {
    return snapshot;
  }

  /**
   * Gets pulls.
   *
   * @param gameName the game name
   * @param bannerType the banner type
   * @return the pulls
   */
  public List<Collectable> getPulls(String gameName, String bannerType) {
    final Map<String, List<Collectable>> byBanner = pulls.get(gameName);
    if (byBanner == null || byBanner.get(bannerType) == null) {
      return Collections.emptyList();
    }
    return byBanner.get(bannerType);
  }
}

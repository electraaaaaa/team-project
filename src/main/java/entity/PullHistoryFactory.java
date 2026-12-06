package entity;

import java.util.List;

/** The type Pull history factory. */
public class PullHistoryFactory {
  /**
   * Create pull history.
   *
   * @param type the type
   * @param totalPulls the total pulls
   * @param currentPity the current pity
   * @param pulllist the pulllist
   * @return the pull history
   */
  public PullHistory create(
      String type, int totalPulls, int currentPity, List<Collectable> pulllist) {
    return new PullHistory(type, totalPulls, currentPity, pulllist);
  }
}

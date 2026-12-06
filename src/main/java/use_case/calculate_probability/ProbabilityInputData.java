package use_case.calculate_probability;

/**
 * input for calculating pull probability. pity and pulls stay as the strings the player typed so
 * the interactor can check them (3a).
 */
public class ProbabilityInputData {
  private final String gameName;
  private final String bannerType;
  private final String currentPity;
  private final String plannedPulls;

  /**
   * makes the input for one calculation.
   *
   * @param gameName the selected game
   * @param bannerType character, weapon, or standard
   * @param currentPity pulls since the last 5-star, as typed
   * @param plannedPulls how many pulls the player plans to make, as typed
   */
  public ProbabilityInputData(
      String gameName, String bannerType, String currentPity, String plannedPulls) {
    this.gameName = gameName;
    this.bannerType = bannerType;
    this.currentPity = currentPity;
    this.plannedPulls = plannedPulls;
  }

  /**
   * Gets game name.
   *
   * @return the game name
   */
  public String getGameName() {
    return gameName;
  }

  /**
   * Gets banner type.
   *
   * @return the banner type
   */
  public String getBannerType() {
    return bannerType;
  }

  /**
   * Gets current pity.
   *
   * @return the current pity
   */
  public String getCurrentPity() {
    return currentPity;
  }

  /**
   * Gets planned pulls.
   *
   * @return the planned pulls
   */
  public String getPlannedPulls() {
    return plannedPulls;
  }
}

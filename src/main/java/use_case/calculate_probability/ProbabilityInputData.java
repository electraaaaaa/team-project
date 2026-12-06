package use_case.calculate_probability;

/** The type Probability input data. */
// pity and pulls are strings so the interactor can check them
public class ProbabilityInputData {
  private final String gameName;
  private final String bannerType;
  private final String currentPity;
  private final String plannedPulls;

  /**
   * Instantiates a new Probability input data.
   *
   * @param gameName the game name
   * @param bannerType the banner type
   * @param currentPity the current pity
   * @param plannedPulls the planned pulls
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

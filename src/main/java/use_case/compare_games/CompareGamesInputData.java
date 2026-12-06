package use_case.compare_games;

/** Input data for comparing the pity systems of two selected games. */
public class CompareGamesInputData {

  private final String game1;
  private final String game2;
  private final int numberOfPulls;
  private final int pity1;
  private final int pity2;
  private final String banner1;
  private final String banner2;

  /**
   * Instantiates a new Compare games input data.
   *
   * @param game1 the game 1
   * @param game2 the game 2
   * @param banner1 the banner 1
   * @param banner2 the banner 2
   * @param numberOfPulls the number of pulls
   * @param pity1 the pity 1
   * @param pity2 the pity 2
   */
  public CompareGamesInputData(
      String game1,
      String game2,
      String banner1,
      String banner2,
      int numberOfPulls,
      int pity1,
      int pity2) {
    this.game1 = game1;
    this.game2 = game2;
    this.numberOfPulls = numberOfPulls;
    this.pity1 = pity1;
    this.pity2 = pity2;
    this.banner1 = banner1;
    this.banner2 = banner2;
  }

  /**
   * Gets game 1.
   *
   * @return the game 1
   */
  public String getGame1() {
    return game1;
  }

  /**
   * Gets game 2.
   *
   * @return the game 2
   */
  public String getGame2() {
    return game2;
  }

  /**
   * Gets number of pulls.
   *
   * @return the number of pulls
   */
  public int getNumberOfPulls() {
    return numberOfPulls;
  }

  /**
   * Gets pity 1.
   *
   * @return the pity 1
   */
  public int getPity1() {
    return pity1;
  }

  /**
   * Gets pity 2.
   *
   * @return the pity 2
   */
  public int getPity2() {
    return pity2;
  }

  /**
   * Gets banner 1.
   *
   * @return the banner 1
   */
  public String getBanner1() {
    return banner1;
  }

  /**
   * Gets banner 2.
   *
   * @return the banner 2
   */
  public String getBanner2() {
    return banner2;
  }
}

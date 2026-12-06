package use_case.compare_games;

/** Output data with comparison results for two games. */
public class CompareGamesOutputData {

  private final String game1;
  private final String game2;
  private final float probability1;
  private final float probability2;

  /**
   * Instantiates a new Compare games output data.
   *
   * @param game1 the game 1
   * @param game2 the game 2
   * @param probability1 the probability 1
   * @param probability2 the probability 2
   */
  public CompareGamesOutputData(
      String game1, String game2, float probability1, float probability2) {
    this.game1 = game1;
    this.game2 = game2;
    this.probability1 = probability1;
    this.probability2 = probability2;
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
   * Gets probability 1.
   *
   * @return the probability 1
   */
  public float getProbability1() {
    return probability1;
  }

  /**
   * Gets probability 2.
   *
   * @return the probability 2
   */
  public float getProbability2() {
    return probability2;
  }
}

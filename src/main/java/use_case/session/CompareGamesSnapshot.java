package use_case.session;

import java.util.Map;

/** The type Compare games snapshot. */
public class CompareGamesSnapshot {
  private final Map<String, String> inputs;
  private final String game1;
  private final String game2;
  private final String probability1;
  private final String probability2;

  /**
   * Instantiates a new Compare games snapshot.
   *
   * @param inputs the inputs
   * @param game1 the game 1
   * @param game2 the game 2
   * @param probability1 the probability 1
   * @param probability2 the probability 2
   */
  public CompareGamesSnapshot(
      Map<String, String> inputs,
      String game1,
      String game2,
      String probability1,
      String probability2) {
    this.inputs = inputs;
    this.game1 = game1;
    this.game2 = game2;
    this.probability1 = probability1;
    this.probability2 = probability2;
  }

  /**
   * Gets inputs.
   *
   * @return the inputs
   */
  public Map<String, String> getInputs() {
    return inputs;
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
  public String getProbability1() {
    return probability1;
  }

  /**
   * Gets probability 2.
   *
   * @return the probability 2
   */
  public String getProbability2() {
    return probability2;
  }
}

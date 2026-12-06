package use_case.calculate_probability;

/** The type Probability output data. */
public class ProbabilityOutputData {
  private final double probability;
  private final boolean guaranteed;
  private final int pullsToHardPity;

  /**
   * Instantiates a new Probability output data.
   *
   * @param probability the probability
   * @param guaranteed the guaranteed
   * @param pullsToHardPity the pulls to hard pity
   */
  public ProbabilityOutputData(double probability, boolean guaranteed, int pullsToHardPity) {
    this.probability = probability;
    this.guaranteed = guaranteed;
    this.pullsToHardPity = pullsToHardPity;
  }

  /**
   * Gets probability.
   *
   * @return the probability
   */
  public double getProbability() {
    return probability;
  }

  /**
   * Is guaranteed boolean.
   *
   * @return the boolean
   */
  public boolean isGuaranteed() {
    return guaranteed;
  }

  /**
   * Gets pulls to hard pity.
   *
   * @return the pulls to hard pity
   */
  public int getPullsToHardPity() {
    return pullsToHardPity;
  }
}

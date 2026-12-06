package use_case.calculate_probability;

/** result of the probability calculation. */
public class ProbabilityOutputData {
  private final double probability;
  private final boolean guaranteed;
  private final int pullsToHardPity;

  /**
   * makes the result.
   *
   * @param probability chance of at least one 5-star, from 0 to 1
   * @param guaranteed true if the planned pulls reach hard pity
   * @param pullsToHardPity pulls left until hard pity
   */
  public ProbabilityOutputData(double probability, boolean guaranteed, int pullsToHardPity) {
    this.probability = probability;
    this.guaranteed = guaranteed;
    this.pullsToHardPity = pullsToHardPity;
  }

  /**
   * chance of getting at least one 5-star.
   *
   * @return the probability, from 0 to 1
   */
  public double getProbability() {
    return probability;
  }

  /**
   * whether a 5-star is guaranteed because the pulls reach hard pity.
   *
   * @return true if it's guaranteed
   */
  public boolean isGuaranteed() {
    return guaranteed;
  }

  /**
   * pulls left until hard pity.
   *
   * @return the pulls left until hard pity
   */
  public int getPullsToHardPity() {
    return pullsToHardPity;
  }
}

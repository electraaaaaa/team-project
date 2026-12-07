package entity;

/**
 * pity rules for one banner: the base 5-star rate, when soft pity starts, how much the rate
 * goes up each pull after that, and the hard pity.
 */
public class PitySystem {
  private final float baseRate;
  private final int softPityStart;
  private final float softPityIncrease;
  private final int hardPity;

  /**
   * Creates the pity rules for one banner.
   *
   * @param baseRate the base rate of the banner for a 5 star.
   * @param softPityStart the exact number when soft pity starts
   * @param softPityIncrease the rate at which soft pity increases
   * @param hardPity the hard pity for this banner.
   */
  public PitySystem(float baseRate, int softPityStart, float softPityIncrease, int hardPity) {
    this.baseRate = baseRate;
    this.softPityStart = softPityStart;
    this.softPityIncrease = softPityIncrease;
    this.hardPity = hardPity;
  }

  /**
   * the pull where a 5-star is guaranteed.
   *
   * @return the hard pity
   */
  public int getHardPity() {
    return hardPity;
  }

  /**
   * Returns the 5 star rate for the given pull.
   *
   * @param pullNumber pulls since the last 5 star (starts at 1)
   * @return the 5 star rate
   */
  public float getRateAt(int pullNumber) {
    if (pullNumber >= hardPity) {
      return 1;
    }
    if (pullNumber >= softPityStart) {
      float rate = baseRate + softPityIncrease * (pullNumber - softPityStart + 1);
      return Math.min(rate, 1);
    }
    return baseRate;
  }

  /**
   * chance of getting at least one 5-star within the planned pulls. it's 1 - P(no 5-star in any
   * pull), so pity resetting after a 5-star doesn't matter here.
   *
   * @param currentPity pulls since the last 5-star
   * @param n_pulls number of planned pulls
   * @return the probability, from 0 to 1
   */
  public float probabilityWithin(int currentPity, int n_pulls) {
    // 1 - P(no 5 star in any pull)
    double noFiveStar = 1.0;
    for (int i = 1; i <= n_pulls; i++) {
      int pullNumber = currentPity + i;
      noFiveStar *= 1.0 - getRateAt(pullNumber);
      if (pullNumber >= hardPity) {
        break;
      }
    }
    return (float) (1.0 - noFiveStar);
  }
}

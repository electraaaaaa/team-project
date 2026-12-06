package entity;

/** Factory for creating PitySystem objects. */
public class PitySystemFactory {

  /**
   * Create pity system.
   *
   * @param baseRate the base rate
   * @param softPityStart the soft pity start
   * @param softPityIncrease the soft pity increase
   * @param hardPity the hard pity
   * @return the pity system
   */
  public PitySystem create(
      float baseRate, int softPityStart, float softPityIncrease, int hardPity) {
    return new PitySystem(baseRate, softPityStart, softPityIncrease, hardPity);
  }
}

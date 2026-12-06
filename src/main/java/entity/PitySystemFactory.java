package entity;

/** Factory for creating PitySystem objects. */
public class PitySystemFactory {

  /**
   * makes the pity rules for one banner.
   *
   * @param baseRate the 5-star rate before soft pity
   * @param softPityStart the pull where soft pity starts
   * @param softPityIncrease how much the rate goes up each pull during soft pity
   * @param hardPity the pull where a 5-star is guaranteed
   * @return the pity system for the banner
   */
  public PitySystem create(
      float baseRate, int softPityStart, float softPityIncrease, int hardPity) {
    return new PitySystem(baseRate, softPityStart, softPityIncrease, hardPity);
  }
}

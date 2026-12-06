package use_case.simulate_pulls;

/** input data for simulate use_case. */
public class SimulateInputData {
  private final String numOfSims;
  private final String pullCountPerSim;
  private final String hardPity;
  private final String softPity;
  private final String baseRate;
  private final String softpityincreaserate;
  private final boolean guaranteedLimited;

  /**
   * Instantiates a new Simulate input data.
   *
   * @param numSims the num sims
   * @param pullCountPerSim the pull count per sim
   * @param hardpity the hardpity
   * @param softpity the softpity
   * @param baserate the baserate
   * @param softpityincreaserate the softpityincreaserate
   * @param guaranteedLimited the guaranteed limited
   */
  public SimulateInputData(
      String numSims,
      String pullCountPerSim,
      String hardpity,
      String softpity,
      String baserate,
      String softpityincreaserate,
      boolean guaranteedLimited) {
    this.numOfSims = numSims;
    this.pullCountPerSim = pullCountPerSim;
    // pity system data
    this.hardPity = hardpity;
    this.softPity = softpity;
    this.baseRate = baserate;
    this.softpityincreaserate = softpityincreaserate;
    this.guaranteedLimited = guaranteedLimited;
  }

  /**
   * Gets num of sims.
   *
   * @return the num of sims
   */
  public String getNumOfSims() {
    return this.numOfSims;
  }

  /**
   * Gets pull count per sim.
   *
   * @return the pull count per sim
   */
  public String getPullCountPerSim() {
    return this.pullCountPerSim;
  }

  /**
   * Gets hard pity.
   *
   * @return the hard pity
   */
  public String getHardPity() {
    return this.hardPity;
  }

  /**
   * Gets soft pity.
   *
   * @return the soft pity
   */
  public String getSoftPity() {
    return this.softPity;
  }

  /**
   * Gets base rate.
   *
   * @return the base rate
   */
  public String getBaseRate() {
    return this.baseRate;
  }

  /**
   * Gets soft pity increase rate.
   *
   * @return the soft pity increase rate
   */
  public String getSoftPityIncreaseRate() {
    return this.softpityincreaserate;
  }

  /**
   * Gets guaranteed limited.
   *
   * @return the guaranteed limited
   */
  public boolean getGuaranteedLimited() {
    return this.guaranteedLimited;
  }
}

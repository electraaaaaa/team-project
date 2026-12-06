package use_case.session;

/** The type Session snapshot. */
public class SessionSnapshot {
  private final ProbabilitySnapshot probability;
  private final ConversionSnapshot conversion;
  private final PullHistorySnapshot pullHistory;
  private final SimulateSnapshot simulate;
  private final CompareGamesSnapshot compareGames;

  /**
   * Instantiates a new Session snapshot.
   *
   * @param probability the probability
   * @param conversion the conversion
   * @param pullHistory the pull history
   * @param simulate the simulate
   * @param compareGames the compare games
   */
  public SessionSnapshot(
      ProbabilitySnapshot probability,
      ConversionSnapshot conversion,
      PullHistorySnapshot pullHistory,
      SimulateSnapshot simulate,
      CompareGamesSnapshot compareGames) {
    this.probability = probability;
    this.conversion = conversion;
    this.pullHistory = pullHistory;
    this.simulate = simulate;
    this.compareGames = compareGames;
  }

  /**
   * Gets probability.
   *
   * @return the probability
   */
  public ProbabilitySnapshot getProbability() {
    return probability;
  }

  /**
   * Gets conversion.
   *
   * @return the conversion
   */
  public ConversionSnapshot getConversion() {
    return conversion;
  }

  /**
   * Gets pull history.
   *
   * @return the pull history
   */
  public PullHistorySnapshot getPullHistory() {
    return pullHistory;
  }

  /**
   * Gets simulate.
   *
   * @return the simulate
   */
  public SimulateSnapshot getSimulate() {
    return simulate;
  }

  /**
   * Gets compare games.
   *
   * @return the compare games
   */
  public CompareGamesSnapshot getCompareGames() {
    return compareGames;
  }
}

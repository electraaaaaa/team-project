package use_case.session;

public class SessionSnapshot {
    private final ProbabilitySnapshot probability;
    private final ConversionSnapshot conversion;
    private final PullHistorySnapshot pullHistory;
    private final SimulateSnapshot simulate;
    private final CompareGamesSnapshot compareGames;

    public SessionSnapshot(ProbabilitySnapshot probability,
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

    public ProbabilitySnapshot getProbability() { return probability; }
    public ConversionSnapshot getConversion() { return conversion; }
    public PullHistorySnapshot getPullHistory() { return pullHistory; }
    public SimulateSnapshot getSimulate() { return simulate; }
    public CompareGamesSnapshot getCompareGames() { return compareGames; }

}

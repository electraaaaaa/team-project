package use_case.session;

public class SessionSnapshot {
    private final ProbabilitySnapshot probability;
    private final ConversionSnapshot conversion;
    private final PullHistorySnapshot pullHistory;
    private final SimulateSnapshot simulate;

    public SessionSnapshot(ProbabilitySnapshot probability,
                           ConversionSnapshot conversion,
                           PullHistorySnapshot pullHistory,
                           SimulateSnapshot simulate) {
        this.probability = probability;
        this.conversion = conversion;
        this.pullHistory = pullHistory;
        this.simulate = simulate;
    }

    public ProbabilitySnapshot getProbability() { return probability; }
    public ConversionSnapshot getConversion() { return conversion; }
    public PullHistorySnapshot getPullHistory() { return pullHistory; }
    public SimulateSnapshot getSimulate() { return simulate; }

}

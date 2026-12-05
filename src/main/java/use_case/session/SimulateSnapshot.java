package use_case.session;

public class SimulateSnapshot {
    private final String numSims;
    private final String pullsPerSim;
    private final String hardPity;
    private final String softPity;
    private final String baseRate;
    private final String softPityIncrease;
    private final boolean guaranteedLimited;
    private final double[] results;
    private final double mean;
    private final double median;
    private final double q1;
    private final double q3;

    public SimulateSnapshot(String numSims, String pullsPerSim, String hardPity,
                            String softPity, String baseRate, String softPityIncrease,
                            boolean guaranteedLimited, double[] results,
                            double mean, double median, double q1, double q3) {
        this.numSims = numSims;
        this.pullsPerSim = pullsPerSim;
        this.hardPity = hardPity;
        this.softPity = softPity;
        this.baseRate = baseRate;
        this.softPityIncrease = softPityIncrease;
        this.guaranteedLimited = guaranteedLimited;
        this.results = results;
        this.mean = mean;
        this.median = median;
        this.q1 = q1;
        this.q3 = q3;
    }

    public String getNumSims() { return numSims; }
    public String getPullsPerSim() { return pullsPerSim; }
    public String getHardPity() { return hardPity; }
    public String getSoftPity() { return softPity; }
    public String getBaseRate() { return baseRate; }
    public String getSoftPityIncrease() { return softPityIncrease; }
    public boolean isGuaranteedLimited() { return guaranteedLimited; }
    public double[] getResults() { return results; }
    public double getMean() { return mean; }
    public double getMedian() { return median; }
    public double getQ1() { return q1; }
    public double getQ3() { return q3; }
}

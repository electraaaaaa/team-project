package use_case.session;

import java.util.Map;

public class SimulateSnapshot {
    private final Map<String, String> inputs;
    private final double mean;
    private final double median;
    private final double q1;
    private final double q3;
    private final String errorState;
    private final HistogramSnapshot histogram;   // null if nothing has been simulated

    public SimulateSnapshot(Map<String, String> inputs, double mean, double median,
                            double q1, double q3, String errorState,
                            HistogramSnapshot histogram) {
        this.inputs = inputs;
        this.mean = mean;
        this.median = median;
        this.q1 = q1;
        this.q3 = q3;
        this.errorState = errorState;
        this.histogram = histogram;
    }

    public Map<String, String> getInputs() {
        return inputs;
    }

    public double getMean() {
        return mean;
    }

    public double getMedian() {
        return median;
    }

    public double getQ1() {
        return q1;
    }

    public double getQ3() {
        return q3;
    }

    public String getErrorState() {
        return errorState;
    }

    public HistogramSnapshot getHistogram() {
        return histogram;
    }
}
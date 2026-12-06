package use_case.session;

import java.util.Map;

/** The type Simulate snapshot. */
public class SimulateSnapshot {
  private final Map<String, String> inputs;
  private final double mean;
  private final double median;
  private final double q1;
  private final double q3;
  private final String errorState;
  private final HistogramSnapshot histogram; // null if nothing has been simulated

  /**
   * Instantiates a new Simulate snapshot.
   *
   * @param inputs the inputs
   * @param mean the mean
   * @param median the median
   * @param q1 the q 1
   * @param q3 the q 3
   * @param errorState the error state
   * @param histogram the histogram
   */
  public SimulateSnapshot(
      Map<String, String> inputs,
      double mean,
      double median,
      double q1,
      double q3,
      String errorState,
      HistogramSnapshot histogram) {
    this.inputs = inputs;
    this.mean = mean;
    this.median = median;
    this.q1 = q1;
    this.q3 = q3;
    this.errorState = errorState;
    this.histogram = histogram;
  }

  /**
   * Gets inputs.
   *
   * @return the inputs
   */
  public Map<String, String> getInputs() {
    return inputs;
  }

  /**
   * Gets mean.
   *
   * @return the mean
   */
  public double getMean() {
    return mean;
  }

  /**
   * Gets median.
   *
   * @return the median
   */
  public double getMedian() {
    return median;
  }

  /**
   * Gets q 1.
   *
   * @return the q 1
   */
  public double getQ1() {
    return q1;
  }

  /**
   * Gets q 3.
   *
   * @return the q 3
   */
  public double getQ3() {
    return q3;
  }

  /**
   * Gets error state.
   *
   * @return the error state
   */
  public String getErrorState() {
    return errorState;
  }

  /**
   * Gets histogram.
   *
   * @return the histogram
   */
  public HistogramSnapshot getHistogram() {
    return histogram;
  }
}

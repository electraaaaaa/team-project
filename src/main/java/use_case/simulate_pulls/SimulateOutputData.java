package use_case.simulate_pulls;

import org.jfree.chart.JFreeChart;

/** the output data for the simulate use case. */
public class SimulateOutputData {
  private final JFreeChart chart;
  private final double mean;
  private final double q1;
  private final double q2; // also the median
  private final double q3;

  /**
   * Instantiates a new Simulate output data.
   *
   * @param chart the chart
   * @param mean the mean
   * @param q1 the q 1
   * @param q2 the q 2
   * @param q3 the q 3
   */
  public SimulateOutputData(JFreeChart chart, double mean, double q1, double q2, double q3) {
    this.chart = chart;
    this.mean = mean;
    this.q1 = q1;
    this.q2 = q2;
    this.q3 = q3;
  }

  /**
   * Gets chart.
   *
   * @return the chart
   */
  public JFreeChart getChart() {
    return chart;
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
   * Gets q 1.
   *
   * @return the q 1
   */
  public double getQ1() {
    return q1;
  }

  /**
   * Gets q 2.
   *
   * @return the q 2
   */
  public double getQ2() {
    return q2;
  }

  /**
   * Gets q 3.
   *
   * @return the q 3
   */
  public double getQ3() {
    return q3;
  }
}

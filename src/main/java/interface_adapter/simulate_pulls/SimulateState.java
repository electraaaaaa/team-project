package interface_adapter.simulate_pulls;

import org.jfree.chart.JFreeChart;

/** The type Simulate state. */
public class SimulateState {
  private JFreeChart chart;
  private double mean = 0;
  private double median = 0;
  private double q1 = 0;
  private double q3 = 0;

  // error state will show the error that has occured
  private String errorState = "";

  /**
   * Gets error state.
   *
   * @return the error state
   */
  public String getErrorState() {
    return this.errorState;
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
   * Sets error state.
   *
   * @param errorState the error state
   */
  public void setErrorState(String errorState) {
    this.errorState = errorState;
  }

  /**
   * Sets chart.
   *
   * @param chart the chart
   */
  public void setChart(JFreeChart chart) {
    this.chart = chart;
  }

  /**
   * Sets mean.
   *
   * @param mean the mean
   */
  public void setMean(double mean) {
    this.mean = mean;
  }

  /**
   * Sets median.
   *
   * @param median the median
   */
  public void setMedian(double median) {
    this.median = median;
  }

  /**
   * Sets q 1.
   *
   * @param q1 the q 1
   */
  public void setQ1(double q1) {
    this.q1 = q1;
  }

  /**
   * Sets q 3.
   *
   * @param q3 the q 3
   */
  public void setQ3(double q3) {
    this.q3 = q3;
  }
}

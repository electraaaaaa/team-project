package use_case.session;

/** The type Histogram snapshot. */
public class HistogramSnapshot {
  private final String title;
  private final String xLabel;
  private final String yLabel;
  private final String seriesName;
  private final double[] binStarts;
  private final double[] binEnds;
  private final double[] frequencies;

  /**
   * Instantiates a new Histogram snapshot.
   *
   * @param title the title
   * @param xLabel the x label
   * @param yLabel the y label
   * @param seriesName the series name
   * @param binStarts the bin starts
   * @param binEnds the bin ends
   * @param frequencies the frequencies
   */
  public HistogramSnapshot(
      String title,
      String xLabel,
      String yLabel,
      String seriesName,
      double[] binStarts,
      double[] binEnds,
      double[] frequencies) {
    this.title = title;
    this.xLabel = xLabel;
    this.yLabel = yLabel;
    this.seriesName = seriesName;
    this.binStarts = binStarts;
    this.binEnds = binEnds;
    this.frequencies = frequencies;
  }

  /**
   * Gets title.
   *
   * @return the title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Gets x label.
   *
   * @return the x label
   */
  public String getXLabel() {
    return xLabel;
  }

  /**
   * Gets y label.
   *
   * @return the y label
   */
  public String getYLabel() {
    return yLabel;
  }

  /**
   * Gets series name.
   *
   * @return the series name
   */
  public String getSeriesName() {
    return seriesName;
  }

  /**
   * Get bin starts double [ ].
   *
   * @return the double [ ]
   */
  public double[] getBinStarts() {
    return binStarts;
  }

  /**
   * Get bin ends double [ ].
   *
   * @return the double [ ]
   */
  public double[] getBinEnds() {
    return binEnds;
  }

  /**
   * Get frequencies double [ ].
   *
   * @return the double [ ]
   */
  public double[] getFrequencies() {
    return frequencies;
  }
}

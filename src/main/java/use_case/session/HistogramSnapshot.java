package use_case.session;

public class HistogramSnapshot {
    private final String title;
    private final String xLabel;
    private final String yLabel;
    private final String seriesName;
    private final double[] binStarts;
    private final double[] binEnds;
    private final double[] frequencies;

    public HistogramSnapshot(String title, String xLabel, String yLabel, String seriesName,
                             double[] binStarts, double[] binEnds, double[] frequencies) {
        this.title = title;
        this.xLabel = xLabel;
        this.yLabel = yLabel;
        this.seriesName = seriesName;
        this.binStarts = binStarts;
        this.binEnds = binEnds;
        this.frequencies = frequencies;
    }

    public String getTitle() {
        return title;
    }

    public String getXLabel() {
        return xLabel;
    }

    public String getYLabel() {
        return yLabel;
    }

    public String getSeriesName() {
        return seriesName;
    }

    public double[] getBinStarts() {
        return binStarts;
    }

    public double[] getBinEnds() {
        return binEnds;
    }

    public double[] getFrequencies() {
        return frequencies;
    }
}

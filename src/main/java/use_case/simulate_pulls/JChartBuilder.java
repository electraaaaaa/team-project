package use_case.simulate_pulls;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.statistics.HistogramDataset;
import org.jfree.data.statistics.HistogramType;

public class JChartBuilder {
    /**
     * creates a chart.
     *
     * @param data the data
     * @return a chart of the simulations.
     */
    public JFreeChart createChart(double[] data) {
        HistogramDataset dataset = new HistogramDataset();
        dataset.setType(HistogramType.FREQUENCY); // Default: raw counts
        dataset.addSeries("Limited hits", data, 20); // 20 bins

        // 3. Create the JFreeChart instance
        return ChartFactory.createHistogram(
                "Number of Limiteds Distribution", // Chart title
                "Number of Limited Hits", // X-Axis label
                "Frequency", // Y-Axis label
                dataset, // Dataset
                PlotOrientation.VERTICAL, // Orientation
                true, // Show legend
                true, // Show tooltips
                false // Show URLs
        );
    }
}

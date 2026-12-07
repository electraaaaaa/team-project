package use_case.simulate_pulls;

import org.jfree.chart.JFreeChart;

public class SimulateFacade {
    private RunSimulationHandler runSimulationHandler = new RunSimulationHandler();
    private JChartBuilder jChartBuilder;
    private StatisticsHandler statisticsHandler = new StatisticsHandler();


    public SimulateFacade(){
        this.runSimulationHandler = new RunSimulationHandler();
        this.jChartBuilder = new JChartBuilder();
        this.statisticsHandler = new StatisticsHandler();
    }
    public double[] runSimulation(int numSims,
                                  int pullCountPerSim,
                                  int hardPity,
                                  int softPity,
                                  double baseRate,
                                  double softPityIncreaseRate,
                                  boolean guaranteeLimited){
        return runSimulationHandler.runSimulation(numSims,
                pullCountPerSim,
                hardPity,
                softPity,
                baseRate,
                softPityIncreaseRate,
                guaranteeLimited);
    }
    public JFreeChart createChart(double[] results){
        return jChartBuilder.createChart(results);
    }
    public double[] findQuartiles(double[] data){
        return statisticsHandler.findQuartiles(data);
    }
    public double mean(double[] data){
        return statisticsHandler.mean(data);
    }
}

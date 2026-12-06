package use_case.simulate_pulls;

import java.util.SplittableRandom;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.statistics.HistogramDataset;
import org.jfree.data.statistics.HistogramType;

/** The Use Case Interactor for the Simulate Use Case. */
public class SimulateInteractor implements SimulateInputBoundary {

  private final SimulateOutputBoundary simulatePresenter;
  private final StatisticsHandler statisticsHandler;

  /**
   * Instantiates a new Simulate interactor.
   *
   * @param simulatePresenter the simulate presenter
   * @param statisticsHandler the statistics handler
   */
  public SimulateInteractor(
      SimulateOutputBoundary simulatePresenter, StatisticsHandler statisticsHandler) {
    this.simulatePresenter = simulatePresenter;
    this.statisticsHandler = statisticsHandler;
  }

  /**
   * Executes the simulate use case.
   *
   * @param simulateInputData the simulate input data
   */
  public void execute(SimulateInputData simulateInputData) {
    // perform all number format checks and PreparefailView if any don't pass

    int numOfSims = -1;
    int pullCountPerSim = -1;
    int hardPity = -1;
    int softPity = -1;
    double baseRate = -1;
    double softPityIncreaseRate = -1;
    boolean guaranteeLimited = simulateInputData.getGuaranteedLimited();
    try {
      numOfSims = Integer.parseInt(simulateInputData.getNumOfSims());
    } catch (NumberFormatException e) {
      // do nothing
    }
    try {
      pullCountPerSim = Integer.parseInt(simulateInputData.getPullCountPerSim());
    } catch (NumberFormatException e) {
      // do nothing
    }
    try {
      hardPity = Integer.parseInt(simulateInputData.getHardPity());
    } catch (NumberFormatException e) {
      // do nothing
    }
    try {
      softPity = Integer.parseInt(simulateInputData.getSoftPity());
    } catch (NumberFormatException e) {
      // do nothing
    }
    try {
      baseRate = Double.parseDouble(simulateInputData.getBaseRate());
    } catch (NumberFormatException e) {
      // do nothing
    }
    try {
      softPityIncreaseRate = Double.parseDouble(simulateInputData.getSoftPityIncreaseRate());
    } catch (NumberFormatException e) {
      // do nothing
    }

    if (numOfSims < 0) {
      simulatePresenter.prepareFailView("The number of simulations is invalid");
    } else if (pullCountPerSim < 0) {
      simulatePresenter.prepareFailView("The Pull Count Per Simulation is invalid");
    } else if (hardPity <= 0) {
      simulatePresenter.prepareFailView("The Hard Pity is invalid");
    } else if (softPity < 0 || softPity >= hardPity) {
      simulatePresenter.prepareFailView(
          "The Soft Pity is invalid must be 0 < soft pity =< hard pity");
    } else if (softPityIncreaseRate < 0) {
      simulatePresenter.prepareFailView(
          "The Soft Pity Increase Rate is invalid, must be Greater than 0");
    } else if (baseRate <= 0.0 || baseRate > 1.0) {
      simulatePresenter.prepareFailView("The base rate is invalid, must be from 0-1");
    } else {
      // otherwise run simulation and prepare success view
      double[] results =
          runSimulation(
              numOfSims,
              pullCountPerSim,
              hardPity,
              softPity,
              baseRate,
              softPityIncreaseRate,
              guaranteeLimited);
      JFreeChart chart = createChart(results);
      double[] quartiles = statisticsHandler.findQuartiles(results);
      double mean = statisticsHandler.mean(results);
      double q1 = quartiles[0];
      double q2 = quartiles[1];
      double q3 = quartiles[2];
      SimulateOutputData simulateOutputData = new SimulateOutputData(chart, mean, q1, q2, q3);
      this.simulatePresenter.prepareSuccessView(simulateOutputData);
    }
  }

  /**
   * Runs a simulation.
   *
   * @param numSims number of sims
   * @param pullCountPerSim pull count per simulation
   * @param hardPity hard pity
   * @param softPity soft pity
   * @param baseRate base rate
   * @param softPityIncreaseRate soft pity increase rate
   * @param guaranteeLimited guarantee limited 5 star
   * @return a double array
   */
  private double[] runSimulation(
      int numSims,
      int pullCountPerSim,
      int hardPity,
      int softPity,
      double baseRate,
      double softPityIncreaseRate,
      boolean guaranteeLimited) {
    double[] results = new double[numSims];
    SplittableRandom rng =
        new SplittableRandom(); // maybe better for doing more simulations? (from AI)

    for (int sim = 0; sim < numSims; sim++) {
      int pity = 0;
      int limitedPulled = 0;
      boolean guaranteedNextLimited = false;

      for (int pull = 0; pull < pullCountPerSim; pull++) {
        pity++;

        double currentRate;
        if (pity >= hardPity) {
          currentRate = 1.0;
        } else if (softPity > 0 && pity >= softPity) {
          int softPullsIntoPity = pity - softPity + 1;
          currentRate = Math.min(1.0, baseRate + softPullsIntoPity * softPityIncreaseRate);
        } else {
          currentRate = baseRate;
        }

        if (rng.nextDouble() < currentRate) {
          // Pulled a 5-star; reset pity counter
          pity = 0;

          if (guaranteeLimited && guaranteedNextLimited) {
            limitedPulled++;
            guaranteedNextLimited = false;
          } else {
            boolean wonFiftyFifty = rng.nextDouble() < 0.5;
            if (wonFiftyFifty) {
              limitedPulled++;
              guaranteedNextLimited = false;
            } else if (guaranteeLimited) {
              guaranteedNextLimited = true;
            }
          }
        }
      }

      results[sim] = limitedPulled;
    }
    return results;
  }

  /**
   * creates a chart.
   *
   * @param data the data
   * @return a chart of the simulations.
   */
  private JFreeChart createChart(double[] data) {
    HistogramDataset dataset = new HistogramDataset();
    dataset.setType(HistogramType.FREQUENCY); // Default: raw counts
    dataset.addSeries("Test Scores", data, 20); // 20 bins

    // 3. Create the JFreeChart instance
    return ChartFactory.createHistogram(
        "Score Distribution", // Chart title
        "Number of Limiteds", // X-Axis label
        "Frequency", // Y-Axis label
        dataset, // Dataset
        PlotOrientation.VERTICAL, // Orientation
        true, // Show legend
        true, // Show tooltips
        false // Show URLs
        );
  }
}

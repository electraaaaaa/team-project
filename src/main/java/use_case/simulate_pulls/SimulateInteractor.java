package use_case.simulate_pulls;

import org.jfree.chart.JFreeChart;

/** The Use Case Interactor for the Simulate Use Case. */
public class SimulateInteractor implements SimulateInputBoundary {

  private final SimulateOutputBoundary simulatePresenter;
  private final SimulateFacade simulateFacade;

  /**
   * Instantiates a new Simulate interactor.
   *
   * @param simulatePresenter the simulate presenter
   */
  public SimulateInteractor(
      SimulateOutputBoundary simulatePresenter) {
    this.simulatePresenter = simulatePresenter;
    this.simulateFacade = new SimulateFacade();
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
              simulateFacade.runSimulation(
              numOfSims,
              pullCountPerSim,
              hardPity,
              softPity,
              baseRate,
              softPityIncreaseRate,
              guaranteeLimited);
      JFreeChart chart = simulateFacade.createChart(results);
      double[] quartiles = simulateFacade.findQuartiles(results);
      double mean = simulateFacade.mean(results);
      double q1 = quartiles[0];
      double q2 = quartiles[1];
      double q3 = quartiles[2];
      SimulateOutputData simulateOutputData = new SimulateOutputData(chart, mean, q1, q2, q3);
      this.simulatePresenter.prepareSuccessView(simulateOutputData);
    }
  }

}

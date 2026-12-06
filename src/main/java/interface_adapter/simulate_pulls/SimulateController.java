package interface_adapter.simulate_pulls;

import use_case.simulate_pulls.SimulateInputBoundary;
import use_case.simulate_pulls.SimulateInputData;

/** The type Simulate controller. */
public class SimulateController {
  private final SimulateInputBoundary simulateUseCaseInteractor;

  /**
   * Instantiates a new Simulate controller.
   *
   * @param simulateUseCaseInteractor the simulate use case interactor
   */
  public SimulateController(SimulateInputBoundary simulateUseCaseInteractor) {
    this.simulateUseCaseInteractor = simulateUseCaseInteractor;
  }

  /**
   * executes the signup Use Case.
   *
   * @param numSims the num sims
   * @param pullCountPerSim the pull count per sim
   * @param hardpity the hardpity
   * @param softpity the softpity
   * @param baserate the baserate
   * @param softpityincreaserate the softpityincreaserate
   * @param guarenteedLimited the guarenteed limited
   */
  public void execute(
      String numSims,
      String pullCountPerSim,
      String hardpity,
      String softpity,
      String baserate,
      String softpityincreaserate,
      boolean guarenteedLimited) {
    final SimulateInputData simulateInputData =
        new SimulateInputData(
            numSims,
            pullCountPerSim,
            hardpity,
            softpity,
            baserate,
            softpityincreaserate,
            guarenteedLimited);
    simulateUseCaseInteractor.execute(simulateInputData);
  }
}

package interface_adapter.simulate_pulls;

import use_case.simulate_pulls.SimulateOutputBoundary;
import use_case.simulate_pulls.SimulateOutputData;

/** The type Simulate presenter. */
public class SimulatePresenter implements SimulateOutputBoundary {

  private final SimulateViewModel simulateViewModel;

  /**
   * Instantiates a new Simulate presenter.
   *
   * @param simulateViewModel the simulate view model
   */
  public SimulatePresenter(SimulateViewModel simulateViewModel) {
    this.simulateViewModel = simulateViewModel;
  }

  @Override
  public void prepareSuccessView(SimulateOutputData data) {
    simulateViewModel.getState().setErrorState("");
    // Output Data Variables
    simulateViewModel.getState().setChart(data.getChart());
    simulateViewModel.getState().setMean(data.getMean());
    simulateViewModel.getState().setMedian(data.getQ2());
    simulateViewModel.getState().setQ1(data.getQ1());
    simulateViewModel.getState().setQ3(data.getQ3());
    simulateViewModel.notifyStateChanged();
  }

  @Override
  public void prepareFailView(String errormessage) {
    simulateViewModel.getState().setErrorState(errormessage);
    simulateViewModel.notifyStateChanged();
  }
}

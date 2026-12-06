package interface_adapter.calculate_probability;

import use_case.calculate_probability.ProbabilityOutputBoundary;
import use_case.calculate_probability.ProbabilityOutputData;

/** The type Probability presenter. */
public class ProbabilityPresenter implements ProbabilityOutputBoundary {
  private final ProbabilityViewModel probabilityViewModel;

  /**
   * Instantiates a new Probability presenter.
   *
   * @param probabilityViewModel the probability view model
   */
  public ProbabilityPresenter(ProbabilityViewModel probabilityViewModel) {
    this.probabilityViewModel = probabilityViewModel;
  }

  @Override
  public void prepareSuccessView(ProbabilityOutputData outputData) {
    final ProbabilityState state = probabilityViewModel.getState();
    state.setProbabilityText(String.format("%.2f%%", outputData.getProbability() * 100));
    if (outputData.isGuaranteed()) {
      state.setGuaranteeMessage(
          "Guaranteed 5-star (hard pity in " + outputData.getPullsToHardPity() + " pulls)");
    } else {
      state.setGuaranteeMessage("");
    }
    state.setErrorMessage("");
    probabilityViewModel.fireStateChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    final ProbabilityState state = probabilityViewModel.getState();
    state.setProbabilityText("");
    state.setGuaranteeMessage("");
    state.setErrorMessage(errorMessage);
    probabilityViewModel.fireStateChanged();
  }
}

package interface_adapter.calculate_probability;

/** ProbabilityView implements this to update the screen when the state changes. */
public interface ProbabilityViewModelListener {
  /** called when the probability state is updated. */
  void stateChanged();
}

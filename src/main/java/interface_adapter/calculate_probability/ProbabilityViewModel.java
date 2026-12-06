package interface_adapter.calculate_probability;

import java.util.ArrayList;
import java.util.List;

/** The type Probability view model. */
public class ProbabilityViewModel {
  /** The constant VIEW_NAME. */
  public static final String VIEW_NAME = "calculate probability";

  private ProbabilityState state = new ProbabilityState();
  private final List<ProbabilityViewModelListener> listeners = new ArrayList<>();

  /**
   * Gets state.
   *
   * @return the state
   */
  public ProbabilityState getState() {
    return state;
  }

  /**
   * Sets state.
   *
   * @param state the state
   */
  public void setState(ProbabilityState state) {
    this.state = state;
  }

  /**
   * Add listener.
   *
   * @param listener the listener
   */
  public void addListener(ProbabilityViewModelListener listener) {
    listeners.add(listener);
  }

  /** tells every listener that the state was updated. */
  public void fireStateChanged() {
    for (ProbabilityViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}

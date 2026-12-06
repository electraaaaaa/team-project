package interface_adapter.calculate_probability;

import java.util.ArrayList;
import java.util.List;

/** holds the current probability state and tells listeners when it changes. */
public class ProbabilityViewModel {
  /** name of this view in the card layout. */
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
   * adds a listener that gets told when the state changes.
   *
   * @param listener the listener to add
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

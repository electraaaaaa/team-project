package interface_adapter.simulate_pulls;

import java.util.ArrayList;
import java.util.List;

/** The type Simulate view model. */
public class SimulateViewModel {
  private final List<SimulateViewModelListener> listeners = new ArrayList<>();

  /** The constant VIEW_NAME. */
  public static final String VIEW_NAME = "Simulate Pulls";

  private SimulateState state = new SimulateState();

  /**
   * Gets state.
   *
   * @return the state
   */
  public SimulateState getState() {
    return state;
  }

  /**
   * Add listener.
   *
   * @param listener the listener
   */
  public void addListener(SimulateViewModelListener listener) {
    listeners.add(listener);
  }

  /** Notify state changed. */
  public void notifyStateChanged() {
    for (SimulateViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}

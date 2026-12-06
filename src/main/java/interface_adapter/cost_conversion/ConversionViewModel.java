package interface_adapter.cost_conversion;

import java.util.ArrayList;
import java.util.List;

/** The view model for the conversion input screen. */
public class ConversionViewModel {

  /** The constant VIEW_NAME. */
  public static final String VIEW_NAME = "cost conversion";

  private final List<ConversionViewModelListener> listeners = new ArrayList<>();

  private ConversionState state = new ConversionState();

  /**
   * Gets state.
   *
   * @return the state
   */
  public ConversionState getState() {
    return state;
  }

  /**
   * Sets state.
   *
   * @param state the state
   */
  public void setState(ConversionState state) {
    this.state = state;
  }

  /**
   * Add listener.
   *
   * @param listener the listener
   */
  public void addListener(ConversionViewModelListener listener) {
    listeners.add(listener);
  }

  /** Notify state changed. */
  public void notifyStateChanged() {
    for (ConversionViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}

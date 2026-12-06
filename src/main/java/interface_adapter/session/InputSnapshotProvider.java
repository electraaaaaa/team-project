package interface_adapter.session;

import java.util.Map;

/**
 * Implemented by views that have input fields whose values are not kept in a state object. Lets the
 * save/load code read and restore those fields without depending on the view package.
 */
public interface InputSnapshotProvider {

  /**
   * Capture inputs map.
   *
   * @return the current value of every input, keyed by a stable name
   */
  Map<String, String> captureInputs();

  /**
   * Puts saved values back into the input fields. Unknown or missing keys are ignored.
   *
   * @param inputs the values returned earlier by captureInputs
   */
  void restoreInputs(Map<String, String> inputs);
}

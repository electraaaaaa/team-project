package use_case.session;

import java.util.Map;

/** The type Probability snapshot. */
public class ProbabilitySnapshot {
  private final Map<String, String> inputs;
  private final String probabilityText;
  private final String guaranteeMessage;
  private final String errorMessage;

  /**
   * Instantiates a new Probability snapshot.
   *
   * @param inputs the inputs
   * @param probabilityText the probability text
   * @param guaranteeMessage the guarantee message
   * @param errorMessage the error message
   */
  public ProbabilitySnapshot(
      Map<String, String> inputs,
      String probabilityText,
      String guaranteeMessage,
      String errorMessage) {
    this.inputs = inputs;
    this.probabilityText = probabilityText;
    this.guaranteeMessage = guaranteeMessage;
    this.errorMessage = errorMessage;
  }

  /**
   * Gets inputs.
   *
   * @return the inputs
   */
  public Map<String, String> getInputs() {
    return inputs;
  }

  /**
   * Gets probability text.
   *
   * @return the probability text
   */
  public String getProbabilityText() {
    return probabilityText;
  }

  /**
   * Gets guarantee message.
   *
   * @return the guarantee message
   */
  public String getGuaranteeMessage() {
    return guaranteeMessage;
  }

  /**
   * Gets error message.
   *
   * @return the error message
   */
  public String getErrorMessage() {
    return errorMessage;
  }
}

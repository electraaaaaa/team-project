package interface_adapter.calculate_probability;

/** what the probability view shows: the probability, the guarantee message, and any error. */
public class ProbabilityState {
  private String probabilityText = "";
  private String guaranteeMessage = "";
  private String errorMessage = "";

  /**
   * Gets probability text.
   *
   * @return the probability text
   */
  public String getProbabilityText() {
    return probabilityText;
  }

  /**
   * Sets probability text.
   *
   * @param probabilityText the probability text
   */
  public void setProbabilityText(String probabilityText) {
    this.probabilityText = probabilityText;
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
   * Sets guarantee message.
   *
   * @param guaranteeMessage the guarantee message
   */
  public void setGuaranteeMessage(String guaranteeMessage) {
    this.guaranteeMessage = guaranteeMessage;
  }

  /**
   * Gets error message.
   *
   * @return the error message
   */
  public String getErrorMessage() {
    return errorMessage;
  }

  /**
   * Sets error message.
   *
   * @param errorMessage the error message
   */
  public void setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
  }
}

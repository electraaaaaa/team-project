package interface_adapter.cost_conversion;

/** Stores the input and result information for the conversion screen. */
public class ConversionState {

  private String gameName = "";
  private String numberOfPulls = "";
  private String targetCurrency = "";

  private String conversionError = "";
  private String costText = "";
  private String warningMessage = "";
  private boolean showingResult = false;

  /**
   * Gets game name.
   *
   * @return the game name
   */
  public String getGameName() {
    return gameName;
  }

  /**
   * Sets game name.
   *
   * @param gameName the game name
   */
  public void setGameName(String gameName) {
    this.gameName = gameName;
  }

  /**
   * Gets number of pulls.
   *
   * @return the number of pulls
   */
  public String getNumberOfPulls() {
    return numberOfPulls;
  }

  /**
   * Sets number of pulls.
   *
   * @param numberOfPulls the number of pulls
   */
  public void setNumberOfPulls(String numberOfPulls) {
    this.numberOfPulls = numberOfPulls;
  }

  /**
   * Gets target currency.
   *
   * @return the target currency
   */
  public String getTargetCurrency() {
    return targetCurrency;
  }

  /**
   * Sets target currency.
   *
   * @param targetCurrency the target currency
   */
  public void setTargetCurrency(String targetCurrency) {
    this.targetCurrency = targetCurrency;
  }

  /**
   * Gets conversion error.
   *
   * @return the conversion error
   */
  public String getConversionError() {
    return conversionError;
  }

  /**
   * Sets conversion error.
   *
   * @param conversionError the conversion error
   */
  public void setConversionError(String conversionError) {
    this.conversionError = conversionError;
  }

  /**
   * Gets cost text.
   *
   * @return the cost text
   */
  public String getCostText() {
    return costText;
  }

  /**
   * Sets cost text.
   *
   * @param costText the cost text
   */
  public void setCostText(String costText) {
    this.costText = costText;
  }

  /**
   * Gets warning message.
   *
   * @return the warning message
   */
  public String getWarningMessage() {
    return warningMessage;
  }

  /**
   * Sets warning message.
   *
   * @param warningMessage the warning message
   */
  public void setWarningMessage(String warningMessage) {
    this.warningMessage = warningMessage;
  }

  /**
   * Is showing result boolean.
   *
   * @return the boolean
   */
  public boolean isShowingResult() {
    return showingResult;
  }

  /**
   * Sets showing result.
   *
   * @param showingResult the showing result
   */
  public void setShowingResult(boolean showingResult) {
    this.showingResult = showingResult;
  }
}

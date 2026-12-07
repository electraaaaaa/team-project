package use_case.session;

/** The type Conversion snapshot. */
public class ConversionSnapshot {
  private final String gameName;
  private final String numberOfPulls;
  private final String targetCurrency;
  private final String costText;
  private final String warningMessage;
  private final String conversionError;
  private final boolean showingResult;

  /**
   * Instantiates a new Conversion snapshot.
   *
   * @param gameName the game name
   * @param numberOfPulls the number of pulls
   * @param targetCurrency the target currency
   * @param costText the cost text
   * @param warningMessage the warning message
   * @param conversionError the conversion error
   * @param showingResult the showing result
   */
  public ConversionSnapshot(
      String gameName,
      String numberOfPulls,
      String targetCurrency,
      String costText,
      String warningMessage,
      String conversionError,
      boolean showingResult) {
    this.gameName = gameName;
    this.numberOfPulls = numberOfPulls;
    this.targetCurrency = targetCurrency;
    this.costText = costText;
    this.warningMessage = warningMessage;
    this.conversionError = conversionError;
    this.showingResult = showingResult;
  }

  /**
   * Gets game name.
   *
   * @return the game name
   */
  public String getGameName() {
    return gameName;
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
   * Gets target currency.
   *
   * @return the target currency
   */
  public String getTargetCurrency() {
    return targetCurrency;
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
   * Gets warning message.
   *
   * @return the warning message
   */
  public String getWarningMessage() {
    return warningMessage;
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
   * Is showing result boolean.
   *
   * @return the boolean
   */
  public boolean isShowingResult() {
    return showingResult;
  }
}

package use_case.cost_conversion;

/** The Input Data for the Conversion Use Case. */
public class ConversionInputData {

  private final String gameName;
  private final int numberOfPulls;
  private final String targetCurrency;

  /**
   * Instantiates a new Conversion input data.
   *
   * @param gameName the game name
   * @param numberOfPulls the number of pulls
   * @param targetCurrency the target currency
   */
  public ConversionInputData(String gameName, int numberOfPulls, String targetCurrency) {
    this.gameName = gameName;
    this.numberOfPulls = numberOfPulls;
    this.targetCurrency = targetCurrency;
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
  public int getNumberOfPulls() {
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
}

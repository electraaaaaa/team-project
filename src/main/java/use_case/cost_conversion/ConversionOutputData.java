package use_case.cost_conversion;

/** The Output Data for the Conversion Use Case. */
public class ConversionOutputData {

  private final double cost;
  private final String currency;
  private final boolean conversionUnavailable;

  /**
   * Instantiates a new Conversion output data.
   *
   * @param cost the cost
   * @param currency the currency
   * @param conversionUnavailable the conversion unavailable
   */
  public ConversionOutputData(double cost, String currency, boolean conversionUnavailable) {
    this.cost = cost;
    this.currency = currency;
    this.conversionUnavailable = conversionUnavailable;
  }

  /**
   * Gets cost.
   *
   * @return the cost
   */
  public double getCost() {
    return cost;
  }

  /**
   * Gets currency.
   *
   * @return the currency
   */
  public String getCurrency() {
    return currency;
  }

  /**
   * Is conversion unavailable boolean.
   *
   * @return the boolean
   */
  public boolean isConversionUnavailable() {
    return conversionUnavailable;
  }
}

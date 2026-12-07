package interface_adapter.cost_conversion;

import use_case.cost_conversion.ConversionInputBoundary;
import use_case.cost_conversion.ConversionInputData;

/** The controller for the Conversion Use Case. */
public class ConversionController {

  private final ConversionInputBoundary interactor;

  /**
   * Instantiates a new Conversion controller.
   *
   * @param interactor the interactor
   */
  public ConversionController(ConversionInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Execute.
   *
   * @param gameName the game name
   * @param numberOfPulls the number of pulls
   * @param targetCurrency the target currency
   */
  public void execute(String gameName, int numberOfPulls, String targetCurrency) {
    ConversionInputData inputData =
        new ConversionInputData(gameName, numberOfPulls, targetCurrency);
    interactor.execute(inputData);
  }
}

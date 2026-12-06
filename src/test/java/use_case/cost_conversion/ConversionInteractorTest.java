package use_case.cost_conversion;

import static org.junit.jupiter.api.Assertions.*;

import data_access.InMemoryGameDataAccessObject;
import entity.Game;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** The type Conversion interactor test. */
class ConversionInteractorTest {

  private static class OutputRecorder implements ConversionOutputBoundary {
    /** The Success. */
    ConversionOutputData success;

    /** The Failure. */
    String failure;

    @Override
    public void prepareSuccessView(ConversionOutputData data) {
      success = data;
    }

    @Override
    public void prepareFailView(String error) {
      failure = error;
    }
  }

  /** Success test. */
  @Test
  void successTest() {
    ConversionInputData inputData = new ConversionInputData("Test Game", 10, "USD");
    OutputRecorder presenter = new OutputRecorder();
    ConversionInputBoundary interactor =
        new ConversionInteractor(
            createGameRepository(), new FakeExchangeRateDataAccess(0.75), presenter);
    interactor.execute(inputData);

    // 10 pulls = 1600 units = CAD 20. CAD 20 * 0.75 = USD 15.
    assertNull(presenter.failure);
    assertNotNull(presenter.success);
    assertEquals(15.0, presenter.success.getCost(), 0.001);
    assertEquals("USD", presenter.success.getCurrency());
    assertFalse(presenter.success.isConversionUnavailable());
  }

  /** Success same currency test. */
  @Test
  void successSameCurrencyTest() {
    ConversionInputData inputData = new ConversionInputData("Test Game", 10, "CAD");
    OutputRecorder presenter = new OutputRecorder();
    ConversionInputBoundary interactor =
        new ConversionInteractor(
            createGameRepository(), new FakeExchangeRateDataAccess(0.75), presenter);
    interactor.execute(inputData);

    assertNull(presenter.failure);
    assertNotNull(presenter.success);
    assertEquals(20.0, presenter.success.getCost(), 0.001);
    assertEquals("CAD", presenter.success.getCurrency());
    assertFalse(presenter.success.isConversionUnavailable());
  }

  /** Failure negative pulls test. */
  @Test
  void failureNegativePullsTest() {
    ConversionInputData inputData = new ConversionInputData("Test Game", -4, "USD");
    OutputRecorder presenter = new OutputRecorder();
    ConversionInputBoundary interactor =
        new ConversionInteractor(
            createGameRepository(), new FakeExchangeRateDataAccess(0.75), presenter);
    interactor.execute(inputData);

    assertNull(presenter.success);
    assertEquals("Number of pulls cannot be negative.", presenter.failure);
  }

  /** Exchange rate unavailable test. */
  @Test
  void exchangeRateUnavailableTest() {
    ConversionInputData inputData = new ConversionInputData("Test Game", 10, "USD");
    OutputRecorder presenter = new OutputRecorder();
    ConversionInputBoundary interactor =
        new ConversionInteractor(
            createGameRepository(), new FakeExchangeRateDataAccess(null), presenter);
    interactor.execute(inputData);

    // Failed conversion should return the original CAD cost.
    assertNull(presenter.failure);
    assertNotNull(presenter.success);
    assertEquals(20.0, presenter.success.getCost(), 0.001);
    assertEquals("CAD", presenter.success.getCurrency());
    assertTrue(presenter.success.isConversionUnavailable());
  }

  private InMemoryGameDataAccessObject createGameRepository() {
    InMemoryGameDataAccessObject repository = new InMemoryGameDataAccessObject();
    Game game =
        new Game("Test Game", "Test Currency", Map.of(160f, 4f, 1600f, 20f), List.of(), List.of());
    repository.addGame(game);
    return repository;
  }

  private static class FakeExchangeRateDataAccess
      implements ConversionExchangeRateDataAccessInterface {
    private final Double rate;

    /**
     * Instantiates a new Fake exchange rate data access.
     *
     * @param rate the rate
     */
    FakeExchangeRateDataAccess(Double rate) {
      this.rate = rate;
    }

    @Override
    public Double getExchangeRate(String originalCurrency, String targetCurrency) {
      assertEquals("CAD", originalCurrency);
      assertEquals("USD", targetCurrency);
      return rate;
    }

    @Override
    public List<String> getSupportedCurrencies() {
      return List.of("CAD", "USD");
    }
  }
}

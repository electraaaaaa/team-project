package interface_adapter.load_session;

import entity.Collectable;
import interface_adapter.calculate_probability.ProbabilityState;
import interface_adapter.calculate_probability.ProbabilityViewModel;
import interface_adapter.compare_games.CompareGamesViewModel;
import interface_adapter.cost_conversion.ConversionState;
import interface_adapter.cost_conversion.ConversionViewModel;
import interface_adapter.pull_history.GPHState;
import interface_adapter.pull_history.PHState;
import interface_adapter.pull_history.PullHistoryViewModel;
import interface_adapter.session.InputSnapshotProvider;
import interface_adapter.simulate_pulls.SimulateState;
import interface_adapter.simulate_pulls.SimulateViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.DefaultIntervalXYDataset;
import use_case.load_session.LoadSessionOutputBoundary;
import use_case.load_session.LoadSessionOutputData;
import use_case.session.*;

/**
 * Presenter for the Load Session use case. Writes the saved values into the existing ViewModel
 * states and input fields, then notifies the views.
 */
public class LoadSessionPresenter implements LoadSessionOutputBoundary {

  private final ProbabilityViewModel probabilityViewModel;
  private final ConversionViewModel conversionViewModel;
  private final PullHistoryViewModel pullHistoryViewModel;
  private final SimulateViewModel simulateViewModel;
  private final CompareGamesViewModel compareGamesViewModel;

  private final InputSnapshotProvider probabilityInputs;
  private final InputSnapshotProvider conversionInputs;
  private final InputSnapshotProvider pullHistoryInputs;
  private final InputSnapshotProvider simulateInputs;
  private final InputSnapshotProvider compareGamesInputs;

  /**
   * Instantiates a new Load session presenter.
   *
   * @param probabilityViewModel the probability view model
   * @param conversionViewModel the conversion view model
   * @param pullHistoryViewModel the pull history view model
   * @param simulateViewModel the simulate view model
   * @param compareGamesViewModel the compare games view model
   * @param probabilityInputs the probability inputs
   * @param conversionInputs the conversion inputs
   * @param pullHistoryInputs the pull history inputs
   * @param simulateInputs the simulate inputs
   * @param compareGamesInputs the compare games inputs
   */
  public LoadSessionPresenter(
      ProbabilityViewModel probabilityViewModel,
      ConversionViewModel conversionViewModel,
      PullHistoryViewModel pullHistoryViewModel,
      SimulateViewModel simulateViewModel,
      CompareGamesViewModel compareGamesViewModel,
      InputSnapshotProvider probabilityInputs,
      InputSnapshotProvider conversionInputs,
      InputSnapshotProvider pullHistoryInputs,
      InputSnapshotProvider simulateInputs,
      InputSnapshotProvider compareGamesInputs) {
    this.probabilityViewModel = probabilityViewModel;
    this.conversionViewModel = conversionViewModel;
    this.pullHistoryViewModel = pullHistoryViewModel;
    this.simulateViewModel = simulateViewModel;
    this.compareGamesViewModel = compareGamesViewModel;
    this.probabilityInputs = probabilityInputs;
    this.conversionInputs = conversionInputs;
    this.pullHistoryInputs = pullHistoryInputs;
    this.simulateInputs = simulateInputs;
    this.compareGamesInputs = compareGamesInputs;
  }

  @Override
  public void prepareSuccessView(LoadSessionOutputData outputData) {
    final SessionSnapshot snapshot = outputData.getSnapshot();
    // Each section is loaded on its own so one bad section cannot block the others.
    loadSafely("probability", () -> loadProbability(snapshot.getProbability()));
    loadSafely("conversion", () -> loadConversion(snapshot.getConversion()));
    loadSafely("pull history", () -> loadPullHistory(snapshot.getPullHistory(), outputData));
    loadSafely("simulate", () -> loadSimulate(snapshot.getSimulate()));
    loadSafely("compare games", () -> loadCompareGames(snapshot.getCompareGames()));
  }

  @Override
  public void prepareNoSavedDataView() {
    // First run: keep the default values.
  }

  @Override
  public void prepareFailView(String errorMessage) {
    System.err.println(errorMessage);
  }

  private void loadSafely(String sectionName, Runnable loader) {
    try {
      loader.run();
    } catch (RuntimeException exception) {
      System.err.println("Could not load saved " + sectionName + " data: " + exception);
    }
  }

  // ------------------------------------------------------------------

  /**
   * Loads the Probability Snapshot.
   *
   * @param saved the saved probability snapshot
   */
  private void loadProbability(ProbabilitySnapshot saved) {
    if (saved == null) {
      return;
    }
    if (saved.getInputs() != null) {
      probabilityInputs.restoreInputs(saved.getInputs());
    }
    final ProbabilityState state = probabilityViewModel.getState();
    state.setProbabilityText(orEmpty(saved.getProbabilityText()));
    state.setGuaranteeMessage(orEmpty(saved.getGuaranteeMessage()));
    state.setErrorMessage(orEmpty(saved.getErrorMessage()));
    probabilityViewModel.fireStateChanged();
  }

  private void loadConversion(ConversionSnapshot saved) {
    if (saved == null) {
      return;
    }
    final Map<String, String> inputs = new HashMap<>();
    inputs.put("game", saved.getGameName());
    inputs.put("pulls", saved.getNumberOfPulls());
    inputs.put("currency", saved.getTargetCurrency());
    conversionInputs.restoreInputs(inputs);

    final ConversionState state = conversionViewModel.getState();
    state.setGameName(orEmpty(saved.getGameName()));
    state.setNumberOfPulls(orEmpty(saved.getNumberOfPulls()));
    state.setTargetCurrency(orEmpty(saved.getTargetCurrency()));
    state.setCostText(orEmpty(saved.getCostText()));
    state.setWarningMessage(orEmpty(saved.getWarningMessage()));
    state.setConversionError(orEmpty(saved.getConversionError()));
    state.setShowingResult(saved.isShowingResult());
    conversionViewModel.notifyStateChanged();
  }

  /**
   * Loads the pull history data.
   *
   * @param saved the saved data
   * @param outputData the output data for the pull history
   */
  private void loadPullHistory(PullHistorySnapshot saved, LoadSessionOutputData outputData) {
    if (saved == null) {
      return;
    }
    if (saved.getInputs() != null) {
      pullHistoryInputs.restoreInputs(saved.getInputs());
    }
    if (saved.getGames() != null) {
      for (PullHistorySnapshot.GameHistorySnapshot game : saved.getGames()) {
        final GPHState gameState = findOrCreateGameState(game.getGameName());
        gameState.setErrorMessage(orEmpty(game.getErrorMessage()));

        // Replace the banners instead of adding to them, so loading twice cannot duplicate.
        final List<PHState> banners = new ArrayList<>();
        if (game.getBanners() != null) {
          for (PullHistorySnapshot.BannerSnapshot banner : game.getBanners()) {
            banners.add(
                toBannerState(banner, outputData.getPulls(game.getGameName(), banner.getType())));
          }
        }
        gameState.setPullHistories(banners);
      }
    }
    pullHistoryViewModel.fireStateChanged();
  }

  /**
   * Loads the compare games data.
   *
   * @param saved the saved compare games snapshot.
   */
  private void loadCompareGames(CompareGamesSnapshot saved) {
    if (saved == null) {
      return;
    }
    if (saved.getInputs() != null) {
      compareGamesInputs.restoreInputs(saved.getInputs());
    }
    // Only restore results if a comparison had actually been run.
    if (saved.getGame1() != null
        && saved.getGame2() != null
        && saved.getProbability1() != null
        && saved.getProbability2() != null) {
      compareGamesViewModel.setResults(
          saved.getGame1(), saved.getGame2(),
          saved.getProbability1(), saved.getProbability2());
    }
  }

  /**
   * Switches the state of the banner.
   *
   * @param saved the saved banner snapshot.
   * @param builtPulls the saved pulls.
   * @return a pull history state.
   */
  private PHState toBannerState(
      PullHistorySnapshot.BannerSnapshot saved, List<Collectable> builtPulls) {
    final List<Integer> savedPities =
        saved.getPities() == null ? new ArrayList<>() : saved.getPities();

    // The table reads pulls and pities side by side, so they must be the same length.
    final int rows = Math.min(builtPulls.size(), savedPities.size());
    final PHState state = new PHState();
    state.setType(orEmpty(saved.getType()));
    // sets the pulls and pities to a new arraylist with the maximum size as the mins.
    state.setTotalPulls(isBlank(saved.getTotalPulls()) ? "0" : saved.getTotalPulls());
    state.setCurrentPity(isBlank(saved.getCurrentPity()) ? "0" : saved.getCurrentPity());
    List<Map<String, Object>> savedPulls = new ArrayList<>();
    for (int i = 0; i < rows; i++) {
      Map<String, Object> pull = new HashMap<>(3);
      pull.put("name", builtPulls.get(i).getName());
      pull.put("type", builtPulls.get(i).getCollectableType());
      pull.put("rarity", builtPulls.get(i).getRarity());
      savedPulls.add(pull);
    }
    state.setPulls(savedPulls);
    state.setPities(new ArrayList<>(savedPities.subList(0, rows)));
    return state;
  }

  /**
   * creates the game state.
   *
   * @param gameName the game name
   * @return the game state
   */
  private GPHState findOrCreateGameState(String gameName) {
    for (GPHState existing : pullHistoryViewModel.getStates()) {
      if (existing.getGameName().equals(gameName)) {
        return existing;
      }
    }
    final GPHState created = new GPHState();
    created.setGameName(gameName);
    pullHistoryViewModel.getStates().add(created);
    return created;
  }

  /**
   * loads the saved simulation.
   *
   * @param saved the saved simulation snapshot.
   */
  private void loadSimulate(SimulateSnapshot saved) {
    if (saved == null) {
      return;
    }
    if (saved.getInputs() != null) {
      simulateInputs.restoreInputs(saved.getInputs());
    }

    final SimulateState state = simulateViewModel.getState();
    state.setMean(saved.getMean());
    state.setMedian(saved.getMedian());
    state.setQ1(saved.getQ1());
    state.setQ3(saved.getQ3());
    final String error = orEmpty(saved.getErrorState());
    state.setErrorState(error);

    final JFreeChart chart = buildChart(saved.getHistogram());
    if (chart != null) {
      state.setChart(chart);
    }

    // Before the first simulation there is nothing to draw, so leave the view alone.
    if (chart != null || !error.isEmpty()) {
      simulateViewModel.notifyStateChanged();
    }
  }

  /**
   * Recreates the histogram chart from saved bins.
   *
   * @param saved the saved bins, may be null
   * @return the chart, or null if nothing usable was saved
   */
  private JFreeChart buildChart(HistogramSnapshot saved) {
    if (saved == null
        || saved.getBinStarts() == null
        || saved.getBinEnds() == null
        || saved.getFrequencies() == null) {
      return null;
    }
    final int count = saved.getFrequencies().length;
    if (saved.getBinStarts().length != count || saved.getBinEnds().length != count) {
      return null;
    }

    final double[] middles = new double[count];
    for (int i = 0; i < count; i++) {
      middles[i] = (saved.getBinStarts()[i] + saved.getBinEnds()[i]) / 2;
    }

    // DefaultIntervalXYDataset expects: x, xStart, xEnd, y, yStart, yEnd.
    final double[][] series = {
      middles,
      saved.getBinStarts(),
      saved.getBinEnds(),
      saved.getFrequencies(),
      saved.getFrequencies(),
      saved.getFrequencies()
    };
    final DefaultIntervalXYDataset dataset = new DefaultIntervalXYDataset();
    dataset.addSeries(orEmpty(saved.getSeriesName()), series);

    return ChartFactory.createHistogram(
        orEmpty(saved.getTitle()),
        orEmpty(saved.getXLabel()),
        orEmpty(saved.getYLabel()),
        dataset,
        PlotOrientation.VERTICAL,
        true,
        true,
        false);
  }

  /**
   * if string is null, return a empty string. otherwise, return the original.
   *
   * @param text the String text.
   * @return the checked text.
   */
  private static String orEmpty(String text) {
    return text == null ? "" : text;
  }

  /**
   * Checks if the string is blank and returns a boolean.
   *
   * @param text the text we want to check.
   * @return true if the text is null.
   */
  private static boolean isBlank(String text) {
    return text == null || text.trim().isEmpty();
  }
}

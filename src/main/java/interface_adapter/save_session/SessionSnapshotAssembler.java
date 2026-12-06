package interface_adapter.save_session;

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
import java.util.List;
import java.util.Map;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.XYPlot;
import org.jfree.data.xy.IntervalXYDataset;
import use_case.session.*;

/**
 * Builds a SessionSnapshot from the ViewModel states plus the input fields that the states do not
 * store.
 */
public class SessionSnapshotAssembler {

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
   * Instantiates a new Session snapshot assembler.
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
  public SessionSnapshotAssembler(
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

  /**
   * Assemble session snapshot.
   *
   * @return the session snapshot
   */
  public SessionSnapshot assemble() {
    return new SessionSnapshot(
        assembleProbability(),
        assembleConversion(),
        assemblePullHistory(),
        assembleSimulate(),
        assembleCompareGames());
  }

  /**
   * Assemble probability snapshot.
   *
   * @return the probability snapshot
   */
  private ProbabilitySnapshot assembleProbability() {
    final ProbabilityState state = probabilityViewModel.getState();
    return new ProbabilitySnapshot(
        probabilityInputs.captureInputs(),
        state.getProbabilityText(),
        state.getGuaranteeMessage(),
        state.getErrorMessage());
  }

  /**
   * Assemble Conversion snapshot.
   *
   * @return the conversion snapshot
   */
  private ConversionSnapshot assembleConversion() {
    final ConversionState state = conversionViewModel.getState();
    // The three inputs come from the view because the state only copies them on "Calculate".
    final Map<String, String> inputs = conversionInputs.captureInputs();
    return new ConversionSnapshot(
        inputs.get("game"),
        inputs.get("pulls"),
        inputs.get("currency"),
        state.getCostText(),
        state.getWarningMessage(),
        state.getConversionError(),
        state.isShowingResult());
  }

  /**
   * Assemble Pull history snapshot.
   *
   * @return the Pull History snapshot
   */
  private PullHistorySnapshot assemblePullHistory() {
    final List<PullHistorySnapshot.GameHistorySnapshot> games = new ArrayList<>();

    for (GPHState gameState : pullHistoryViewModel.getStates()) {
      final List<PullHistorySnapshot.BannerSnapshot> banners = new ArrayList<>();

      for (PHState banner : gameState.getPullHistories()) {
        final List<PullHistorySnapshot.PullSnapshot> pulls = new ArrayList<>();
        for (Map<String, Object> pull : banner.getPulls()) {
          String name = pull.get("name").toString();
          String type = pull.get("type").toString();
          int rarity = Integer.parseInt(pull.get("rarity").toString());
          pulls.add(new PullHistorySnapshot.PullSnapshot(name, type, rarity));
        }
        banners.add(
            new PullHistorySnapshot.BannerSnapshot(
                banner.getType(),
                banner.getTotalPulls(),
                banner.getCurrentPity(),
                pulls,
                new ArrayList<>(banner.getPities())));
      }

      games.add(
          new PullHistorySnapshot.GameHistorySnapshot(
              gameState.getGameName(), gameState.getErrorMessage(), banners));
    }
    return new PullHistorySnapshot(pullHistoryInputs.captureInputs(), games);
  }

  /**
   * Assemble Simulate snapshot.
   *
   * @return the simulate snapshot
   */
  private SimulateSnapshot assembleSimulate() {
    final SimulateState state = simulateViewModel.getState();
    return new SimulateSnapshot(
        simulateInputs.captureInputs(),
        state.getMean(),
        state.getMedian(),
        state.getQ1(),
        state.getQ3(),
        state.getErrorState(),
        extractHistogram(state.getChart()));
  }

  /**
   * Assemble compare games snapshot.
   *
   * @return the compare games snapshot
   */
  private CompareGamesSnapshot assembleCompareGames() {
    return new CompareGamesSnapshot(
        compareGamesInputs.captureInputs(),
        compareGamesViewModel.getGame1(),
        compareGamesViewModel.getGame2(),
        compareGamesViewModel.getProbability1(),
        compareGamesViewModel.getProbability2());
  }

  /**
   * Reads the bins back out of a histogram chart.
   *
   * @param chart the chart currently shown, may be null
   * @return the bins, or null if there is no histogram to save
   */
  private HistogramSnapshot extractHistogram(JFreeChart chart) {
    if (chart == null || !(chart.getPlot() instanceof XYPlot)) {
      return null;
    }
    final XYPlot plot = (XYPlot) chart.getPlot();
    if (!(plot.getDataset() instanceof IntervalXYDataset)) {
      return null;
    }
    final IntervalXYDataset data = (IntervalXYDataset) plot.getDataset();
    if (data.getSeriesCount() == 0) {
      return null;
    }

    final int count = data.getItemCount(0);
    final double[] starts = new double[count];
    final double[] ends = new double[count];
    final double[] frequencies = new double[count];
    for (int i = 0; i < count; i++) {
      starts[i] = data.getStartXValue(0, i);
      ends[i] = data.getEndXValue(0, i);
      frequencies[i] = data.getYValue(0, i);
    }

    final String title = chart.getTitle() == null ? "" : chart.getTitle().getText();
    return new HistogramSnapshot(
        title,
        plot.getDomainAxis().getLabel(),
        plot.getRangeAxis().getLabel(),
        String.valueOf(data.getSeriesKey(0)),
        starts,
        ends,
        frequencies);
  }
}

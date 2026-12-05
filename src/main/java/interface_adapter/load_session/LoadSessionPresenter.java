package interface_adapter.load_session;

import entity.Collectable;
import entity.CollectableFactory;
import interface_adapter.calculate_probability.ProbabilityState;
import interface_adapter.calculate_probability.ProbabilityViewModel;
import interface_adapter.cost_conversion.ConversionState;
import interface_adapter.cost_conversion.ConversionViewModel;
import interface_adapter.pull_history.GamePullHistoryState;
import interface_adapter.pull_history.PullHistoryState;
import interface_adapter.pull_history.PullHistoryViewModel;
import interface_adapter.session.InputSnapshotProvider;
import interface_adapter.simulate_pulls.SimulateState;
import interface_adapter.simulate_pulls.SimulateViewModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.DefaultIntervalXYDataset;
import use_case.load_session.LoadSessionOutputBoundary;
import use_case.load_session.LoadSessionOutputData;
import use_case.session.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Presenter for the Load Session use case. Writes the saved values into the existing
 * ViewModel states and input fields, then notifies the views.
 */
public class LoadSessionPresenter implements LoadSessionOutputBoundary {

    private final ProbabilityViewModel probabilityViewModel;
    private final ConversionViewModel conversionViewModel;
    private final PullHistoryViewModel pullHistoryViewModel;
    private final SimulateViewModel simulateViewModel;

    private final InputSnapshotProvider probabilityInputs;
    private final InputSnapshotProvider conversionInputs;
    private final InputSnapshotProvider pullHistoryInputs;
    private final InputSnapshotProvider simulateInputs;

    /** Rebuilds a Collectable from its saved name. */
    private final CollectableFactory collectableCreator;

    public LoadSessionPresenter(ProbabilityViewModel probabilityViewModel,
                                ConversionViewModel conversionViewModel,
                                PullHistoryViewModel pullHistoryViewModel,
                                SimulateViewModel simulateViewModel,
                                InputSnapshotProvider probabilityInputs,
                                InputSnapshotProvider conversionInputs,
                                InputSnapshotProvider pullHistoryInputs,
                                InputSnapshotProvider simulateInputs,
                                CollectableFactory collectableCreator) { //TODO: complete collectible creator
        this.probabilityViewModel = probabilityViewModel;
        this.conversionViewModel = conversionViewModel;
        this.pullHistoryViewModel = pullHistoryViewModel;
        this.simulateViewModel = simulateViewModel;
        this.probabilityInputs = probabilityInputs;
        this.conversionInputs = conversionInputs;
        this.pullHistoryInputs = pullHistoryInputs;
        this.simulateInputs = simulateInputs;
        this.collectableCreator = collectableCreator;
    }

    @Override
    public void prepareSuccessView(LoadSessionOutputData outputData) {
        final SessionSnapshot snapshot = outputData.getSnapshot();
        // Each section is loaded on its own so one bad section cannot block the others.
        loadSafely("probability", () -> loadProbability(snapshot.getProbability()));
        loadSafely("conversion", () -> loadConversion(snapshot.getConversion()));
        loadSafely("pull history", () -> loadPullHistory(snapshot.getPullHistory()));
        loadSafely("simulate", () -> loadSimulate(snapshot.getSimulate()));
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
        }
        catch (RuntimeException exception) {
            System.err.println("Could not load saved " + sectionName + " data: " + exception);
        }
    }

    // ------------------------------------------------------------------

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

    private void loadPullHistory(PullHistorySnapshot saved) {
        if (saved == null) {
            return;
        }
        if (saved.getInputs() != null) {
            pullHistoryInputs.restoreInputs(saved.getInputs());
        }
        if (saved.getGames() != null) {
            for (PullHistorySnapshot.GameHistorySnapshot game : saved.getGames()) {
                final GamePullHistoryState gameState = findOrCreateGameState(game.getGameName());
                gameState.setErrorMessage(orEmpty(game.getErrorMessage()));

                // Replace the banners instead of adding to them, so loading twice cannot duplicate.
                final List<PullHistoryState> banners = new ArrayList<>();
                if (game.getBanners() != null) {
                    for (PullHistorySnapshot.BannerSnapshot banner : game.getBanners()) {
                        banners.add(toBannerState(banner));
                    }
                }
                gameState.setPullHistories(banners);
            }
        }
        pullHistoryViewModel.fireStateChanged();
    }

    private PullHistoryState toBannerState(PullHistorySnapshot.BannerSnapshot saved) {
        final List<PullHistorySnapshot.PullSnapshot> savedPulls = saved.getPulls() == null
                ? new ArrayList<>() : saved.getPulls();
        final List<Integer> savedPities = saved.getPities() == null
                ? new ArrayList<>() : saved.getPities();

        // The table reads pulls and pities side by side, so they must be the same length.
        final int rows = Math.min(savedPulls.size(), savedPities.size());
        final List<Collectable> pulls = new ArrayList<>();
        final List<Integer> pities = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            pulls.add(collectableCreator.create(savedPulls.get(i).getName(),savedPulls.get(i).getType(),savedPulls.get(i).getRarity()));
            pities.add(savedPities.get(i));
        }

        final PullHistoryState state = new PullHistoryState();
        state.setType(orEmpty(saved.getType()));
        // The view parses this as an integer, so never leave it blank.
        state.setTotalPulls(isBlank(saved.getTotalPulls()) ? "0" : saved.getTotalPulls());
        state.setCurrentPity(isBlank(saved.getCurrentPity()) ? "0" : saved.getCurrentPity());
        state.setPulls(pulls);
        state.setPities(pities);
        return state;
    }

    private GamePullHistoryState findOrCreateGameState(String gameName) {
        for (GamePullHistoryState existing : pullHistoryViewModel.getStates()) {
            if (existing.getGameName().equals(gameName)) {
                return existing;
            }
        }
        final GamePullHistoryState created = new GamePullHistoryState();
        created.setGameName(gameName);
        pullHistoryViewModel.getStates().add(created);
        return created;
    }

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
     * @param saved the saved bins, may be null
     * @return the chart, or null if nothing usable was saved
     */
    private JFreeChart buildChart(HistogramSnapshot saved) {
        if (saved == null || saved.getBinStarts() == null || saved.getBinEnds() == null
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
                middles, saved.getBinStarts(), saved.getBinEnds(),
                saved.getFrequencies(), saved.getFrequencies(), saved.getFrequencies()};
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

    private static String orEmpty(String text) {
        return text == null ? "" : text;
    }

    private static boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}

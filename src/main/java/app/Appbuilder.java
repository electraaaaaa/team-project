package app;

import data_access.*;
import entity.*;
import interface_adapter.calculate_probability.ProbabilityController;
import interface_adapter.calculate_probability.ProbabilityPresenter;
import interface_adapter.calculate_probability.ProbabilityViewModel;
import interface_adapter.compare_games.CompareGamesController;
import interface_adapter.compare_games.CompareGamesPresenter;
import interface_adapter.compare_games.CompareGamesViewModel;
import interface_adapter.cost_conversion.ConversionController;
import interface_adapter.cost_conversion.ConversionPresenter;
import interface_adapter.cost_conversion.ConversionViewModel;
import interface_adapter.load_session.LoadSessionController;
import interface_adapter.load_session.LoadSessionPresenter;
import interface_adapter.pull_history.PullHistoryController;
import interface_adapter.pull_history.PullHistoryPresenter;
import interface_adapter.pull_history.PullHistoryViewModel;
import interface_adapter.save_session.SaveSessionController;
import interface_adapter.save_session.SaveSessionPresenter;
import interface_adapter.save_session.SessionSnapshotAssembler;
import interface_adapter.simulate_pulls.SimulateController;
import interface_adapter.simulate_pulls.SimulatePresenter;
import interface_adapter.simulate_pulls.SimulateViewModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import use_case.calculate_probability.ProbabilityInputBoundary;
import use_case.calculate_probability.ProbabilityInteractor;
import use_case.calculate_probability.ProbabilityOutputBoundary;
import use_case.compare_games.CompareGamesInteractor;
import use_case.cost_conversion.ConversionInputBoundary;
import use_case.cost_conversion.ConversionInteractor;
import use_case.cost_conversion.ConversionOutputBoundary;
import use_case.load_session.LoadSessionInteractor;
import use_case.load_session.LoadSessionOutputBoundary;
import use_case.pull_history.PullHistoryDataAccessInterface;
import use_case.pull_history.PullHistoryInputBoundary;
import use_case.pull_history.PullHistoryInteractor;
import use_case.pull_history.PullHistoryOutputBoundary;
import use_case.save_session.SaveSessionInteractor;
import use_case.save_session.SaveSessionOutputBoundary;
import use_case.simulate_pulls.SimulateInputBoundary;
import use_case.simulate_pulls.SimulateInteractor;
import use_case.simulate_pulls.SimulateOutputBoundary;
import use_case.simulate_pulls.StatisticsHandler;
import view.CompareGamesView;
import view.ConversionView;
import view.ProbabilityView;
import view.PullHistoryView;
import view.SimulateView;

// add each use case's view and use case here

/** Builds the Application. */
public class Appbuilder {
  private static final int AUTOSAVE_DELAY_MILLIS = 1000;

  private final JPanel cardPanel = new JPanel();
  private final CardLayout cardLayout = new CardLayout();

  /** The Collectable factory. */
  CollectableFactory collectableFactory = new CollectableFactory();

  /** The Game pull histories factory. */
  GamePullHistoriesFactory gamePullHistoriesFactory = new GamePullHistoriesFactory();

  /** The Pull history factory. */
  PullHistoryFactory pullHistoryFactory = new PullHistoryFactory();

  /** The Game factory. */
  GameFactory gameFactory = new GameFactory();

  private final InMemoryGameDataAccessObject gameDataAccessObject =
          new InMemoryGameDataAccessObject();

  private final StarRailPullHistoryDataAccessObject starRailPullHistoryDataAccessObject =
          new StarRailPullHistoryDataAccessObject(
                  collectableFactory, gamePullHistoriesFactory, pullHistoryFactory);

  private final GenshinPullHistoryDataAccessObject genshinPullHistoryDataAccessObject =
          new GenshinPullHistoryDataAccessObject(
                  collectableFactory, gamePullHistoriesFactory, pullHistoryFactory);

  /** The Dao map. */
  Map<String, PullHistoryDataAccessInterface> daoMap =
          Map.of(
                  "Genshin Impact",
                  genshinPullHistoryDataAccessObject,
                  "Honkai: Star Rail",
                  starRailPullHistoryDataAccessObject);

  private final GenshinGameDataAccessObject genshinGameDataAccessObject =
          new GenshinGameDataAccessObject(gameFactory);

  private final StarRailGameDataAccessObject starRailGameDataAccessObject =
          new StarRailGameDataAccessObject(gameFactory);

  private final GameDataDataAccessObject gameDataDataAccessObject =
          new GameDataDataAccessObject(starRailGameDataAccessObject, genshinGameDataAccessObject);

  private final ExchangeRateDataAccessObject exchangeRateDataAccessObject =
          new ExchangeRateDataAccessObject();

  private final List<Game> games;

  private ProbabilityViewModel probabilityViewModel;
  private ProbabilityView probabilityView;

  private CompareGamesViewModel compareViewModel;
  private CompareGamesView compareView;

  private ConversionViewModel conversionViewModel;
  private ConversionView conversionView;

  private PullHistoryViewModel pullHistoryViewModel;
  private PullHistoryView pullHistoryView;

  private SimulateViewModel simulateViewModel;
  private SimulateView simulateView;

  private LoadSessionController loadSessionController;
  private AutoSaver autoSaver;

  /** The AppBuilder Constructor. */
  public Appbuilder() {
    this.games = gameDataDataAccessObject.getAllGames();
    cardPanel.setLayout(cardLayout);
  }

  /** Adds the Probability View to the App. @return the appbuilder */
  public Appbuilder addProbabilityView() {

    // Keep Seoyun UC 1
    probabilityViewModel = new ProbabilityViewModel();
    probabilityView =
            new ProbabilityView(
                    probabilityViewModel,
                    gameDataAccessObject.getGameNames(),
                    gameDataAccessObject.getBannerTypes());

    // Add Rebecca UC 4
    compareViewModel = new CompareGamesViewModel();

    CompareGamesPresenter comparePresenter =
            new CompareGamesPresenter(compareViewModel);

    CompareGamesInteractor compareInteractor =
            new CompareGamesInteractor(gameDataAccessObject, comparePresenter);

    CompareGamesController compareController =
            new CompareGamesController(compareInteractor);

    compareView = new CompareGamesView(compareController, compareViewModel);

    // Add both use cases under the Probability page.
    JTabbedPane probabilityTabs = new JTabbedPane();

    probabilityTabs.addTab("Single Game", probabilityView);
    probabilityTabs.addTab("Compare Games", compareView);

    // Register the tabs as the Probability page.
    cardPanel.add(probabilityTabs, probabilityView.getViewName());

    return this;
  }

  /** Adds the Probability Use Case to the App. @return the appbuilder */
  public Appbuilder addProbabilityUseCase() {
    final ProbabilityOutputBoundary probabilityOutputBoundary =
            new ProbabilityPresenter(probabilityViewModel);

    final ProbabilityInputBoundary probabilityInteractor =
            new ProbabilityInteractor(gameDataAccessObject, probabilityOutputBoundary);

    probabilityView.setProbabilityController(
            new ProbabilityController(probabilityInteractor));

    return this;
  }

  /** Adds the Conversion View to the App. @return the appbuilder */
  public Appbuilder addConversionView() {
    List<String> gameNames = new ArrayList<>();

    for (Game game : games) {
      gameDataAccessObject.addGame(game);
      gameNames.add(game.getName());
    }

    List<String> currencies =
            exchangeRateDataAccessObject.getSupportedCurrencies();

    conversionViewModel = new ConversionViewModel();

    conversionView =
            new ConversionView(conversionViewModel, gameNames, currencies);

    conversionView.setExitAction(
            () -> cardLayout.show(cardPanel, ProbabilityViewModel.VIEW_NAME));

    cardPanel.add(conversionView, ConversionViewModel.VIEW_NAME);

    return this;
  }

  /** Adds the Conversion Use Case to the App. @return the appbuilder */
  public Appbuilder addConversionUseCase() {
    final ConversionOutputBoundary conversionOutputBoundary =
            new ConversionPresenter(conversionViewModel);

    final ConversionInputBoundary conversionInteractor =
            new ConversionInteractor(
                    gameDataAccessObject,
                    exchangeRateDataAccessObject,
                    conversionOutputBoundary);

    conversionView.setConversionController(
            new ConversionController(conversionInteractor));

    return this;
  }

  /** Adds the Pull History View to the App. @return the appbuilder */
  public Appbuilder addPullHistoryView() {
    pullHistoryViewModel = new PullHistoryViewModel();

    pullHistoryView =
            new PullHistoryView(
                    gameDataDataAccessObject.getGameNames(),
                    pullHistoryViewModel);

    cardPanel.add(pullHistoryView, PullHistoryViewModel.VIEW_NAME);

    return this;
  }

  /** Adds the Pull History Use Case to the App. @return the appbuilder */
  public Appbuilder addPullHistoryUseCase() {
    PullHistoryOutputBoundary pullHistoryPresenter =
            new PullHistoryPresenter(pullHistoryViewModel);

    PullHistoryInputBoundary pullHistoryInteractor =
            new PullHistoryInteractor(daoMap, pullHistoryPresenter);

    PullHistoryController pullHistoryController =
            new PullHistoryController(pullHistoryInteractor);

    pullHistoryView.setPullHistoryController(pullHistoryController);

    return this;
  }

  /** Adds the Simulate Pull View to the App. @return the appbuilder */
  public Appbuilder addSimulateView() {
    simulateViewModel = new SimulateViewModel();
    simulateView = new SimulateView(simulateViewModel);

    cardPanel.add(simulateView, simulateViewModel.VIEW_NAME);

    return this;
  }

  /** Adds the Simulate Pull Use Case to the App. @return the appbuilder */
  public Appbuilder addSimulateUseCase() {
    SimulateOutputBoundary simulatePresenter =
            new SimulatePresenter(simulateViewModel);

    SimulateInputBoundary simulateInteractor =
            new SimulateInteractor(simulatePresenter);

    SimulateController simulateController =
            new SimulateController(simulateInteractor);

    simulateView.setSimulateController(simulateController);

    return this;
  }

  /**
   * Wires the Save Session and Load Session use cases.
   * Call after every view and use case has been added.
   * The actual load and autosave listeners are started in build().
   *
   * @return the appbuilder
   */
  public Appbuilder addSessionPersistence() {
    final JsonSessionDataAccessObject sessionDataAccessObject =
            new JsonSessionDataAccessObject(
                    JsonSessionDataAccessObject.defaultLocation());

    // Save
    final SaveSessionOutputBoundary savePresenter =
            new SaveSessionPresenter();

    final SaveSessionInteractor saveInteractor =
            new SaveSessionInteractor(sessionDataAccessObject, savePresenter);

    final SessionSnapshotAssembler assembler =
            new SessionSnapshotAssembler(
                    probabilityViewModel,
                    conversionViewModel,
                    pullHistoryViewModel,
                    simulateViewModel,
                    compareViewModel,
                    probabilityView,
                    conversionView,
                    pullHistoryView,
                    simulateView,
                    compareView);

    autoSaver =
            new AutoSaver(
                    new SaveSessionController(saveInteractor, assembler),
                    AUTOSAVE_DELAY_MILLIS);

    // Load
    final LoadSessionOutputBoundary loadPresenter =
            new LoadSessionPresenter(
                    probabilityViewModel,
                    conversionViewModel,
                    pullHistoryViewModel,
                    simulateViewModel,
                    compareViewModel,
                    probabilityView,
                    conversionView,
                    pullHistoryView,
                    simulateView,
                    compareView);

    loadSessionController =
            new LoadSessionController(
                    new LoadSessionInteractor(
                            sessionDataAccessObject,
                            loadPresenter,
                            collectableFactory));

    return this;
  }

  /**
   * Connects the Cost Conversion View with the Probability Use Case.
   */
  private void showCostConversionFromProbability() {
    conversionView.setInputs(
            probabilityView.getSelectedGame(),
            probabilityView.getPlannedPulls());

    cardLayout.show(cardPanel, ConversionViewModel.VIEW_NAME);
  }

  // NEW: Connect Compare Games to the existing Pull Cost screen.
  /**
   * Opens Pull Cost using the selected game's comparison inputs.
   *
   * @param game the selected game
   * @param pulls the number of planned pulls
   */
  private void showCostConversionFromCompare(String game, int pulls) {
    conversionView.setInputs(game, String.valueOf(pulls));
    cardLayout.show(cardPanel, ConversionViewModel.VIEW_NAME);
  }


  /** Builds the Application. @return the j frame */
  public JFrame build() {
    final JFrame application =
            new JFrame("Gacha Game Pull Analysis");

    // Navigation sidebar.
    JPanel navigationPanel = new JPanel();
    navigationPanel.setLayout(new GridLayout(0, 1, 5, 5));

    JButton probabilityButton = new JButton("Probability");
    JButton conversionButton = new JButton("Pull Cost");
    JButton pullHistoryButton = new JButton("Pull History");
    JButton simulateButton = new JButton("Simulate Pulls");

    navigationPanel.add(probabilityButton);
    navigationPanel.add(conversionButton);
    navigationPanel.add(pullHistoryButton);
    navigationPanel.add(simulateButton);

    // Switch between views when buttons are clicked.
    probabilityButton.addActionListener(
            event -> cardLayout.show(
                    cardPanel, ProbabilityViewModel.VIEW_NAME));

    conversionButton.addActionListener(
            event -> cardLayout.show(
                    cardPanel, ConversionViewModel.VIEW_NAME));

    pullHistoryButton.addActionListener(
            event -> cardLayout.show(
                    cardPanel, PullHistoryViewModel.VIEW_NAME));

    simulateButton.addActionListener(
            event -> cardLayout.show(
                    cardPanel, SimulateViewModel.VIEW_NAME));

    // Existing single-game cost conversion.
    probabilityView.setConvertToCostAction(
            this::showCostConversionFromProbability);

    // NEW: Connect both Compare Games cost buttons.
    compareView.setConvertToCostAction(
            this::showCostConversionFromCompare);

    JPanel mainPanel = new JPanel(new BorderLayout());

    // Assemble the navigation and the cards.
    mainPanel.add(navigationPanel, BorderLayout.WEST);
    mainPanel.add(cardPanel, BorderLayout.CENTER);

    application.add(mainPanel);

    // Show Probability by default.
    cardLayout.show(cardPanel, ProbabilityViewModel.VIEW_NAME);

    application.pack();
    application.setSize(900, 600);
    application.setLocationRelativeTo(null);

    startSessionPersistence(application);

    return application;
  }

  /** Loads the saved session, then starts saving automatically. */
  private void startSessionPersistence(JFrame application) {
    if (loadSessionController == null || autoSaver == null) {
      return;
    }

    // Load after setting cost actions.
    loadSessionController.execute();

    // Register after loading so loading itself does not trigger a save.
    probabilityViewModel.addListener(() -> autoSaver.requestSave());

    compareViewModel.addListener(autoSaver::requestSave);

    conversionViewModel.addListener(() -> autoSaver.requestSave());

    pullHistoryViewModel.addListener(() -> autoSaver.requestSave());

    simulateViewModel.addListener(() -> autoSaver.requestSave());

    application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    application.addWindowListener(
            new WindowAdapter() {
              @Override
              public void windowClosing(WindowEvent event) {
                autoSaver.saveNow();
              }
            });
  }
}

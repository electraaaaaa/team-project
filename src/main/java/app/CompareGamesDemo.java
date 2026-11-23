
package app;

import data_access.GenshinGameDataAccessObject;
import data_access.StarRailGameDataAccessObject;
import entity.Game;
import entity.GameFactory;
import entity.PitySystem;
import interface_adapter.compare_games.CompareGamesController;
import interface_adapter.compare_games.CompareGamesPresenter;
import interface_adapter.compare_games.CompareGamesViewModel;
import use_case.compare_games.CompareGamesInteractor;
import view.CompareGamesView;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Temporary demo for testing the Compare Across Games use case.
 */
public class CompareGamesDemo {

    public static void main(String[] args) {

        // Create the factory used by the game data access objects.
        GameFactory gameFactory = new GameFactory();

        // Load game and banner data using teammates' code.
        GenshinGameDataAccessObject genshinDAO =
                new GenshinGameDataAccessObject(gameFactory);

        StarRailGameDataAccessObject starRailDAO =
                new StarRailGameDataAccessObject(gameFactory);

        Map<String, Game> gameData = new HashMap<>();

        Game genshin = genshinDAO.getGame();
        Game starRail = starRailDAO.getGame();

        gameData.put("Genshin Impact", genshin);
        gameData.put("Honkai: Star Rail", starRail);

        SwingUtilities.invokeLater(() -> {

            // Keep temporary pity systems for probability calculations.
            Map<String, PitySystem> pitySystems = new HashMap<>();

            pitySystems.put("Genshin Impact",
                    new PitySystem(0.006f, 74, 0.06f, 90));

            pitySystems.put("Honkai: Star Rail",
                    new PitySystem(0.006f, 74, 0.06f, 90));

            // Create ViewModel and Presenter.
            CompareGamesViewModel viewModel =
                    new CompareGamesViewModel();

            CompareGamesPresenter presenter =
                    new CompareGamesPresenter(viewModel);

            // Create Interactor and Controller.
            CompareGamesInteractor interactor =
                    new CompareGamesInteractor(pitySystems, presenter);

            CompareGamesController controller =
                    new CompareGamesController(interactor);

            // Create View with actual game and banner data.
            CompareGamesView view =
                    new CompareGamesView(controller, viewModel, gameData);

            // Display GUI.
            JFrame frame = new JFrame("Compare Across Games");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(view);
            frame.setSize(700, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

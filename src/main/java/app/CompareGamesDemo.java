package app;

import data_access.InMemoryGameDataAccessObject;
import interface_adapter.compare_games.CompareGamesController;
import interface_adapter.compare_games.CompareGamesPresenter;
import interface_adapter.compare_games.CompareGamesViewModel;
import use_case.compare_games.CompareGamesInteractor;
import view.CompareGamesView;

import javax.swing.*;

/**
 * Temporary demo for testing the Compare Across Games use case.
 */
public class CompareGamesDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Load pity systems for different games and banner types.
            InMemoryGameDataAccessObject dataAccess =
                    new InMemoryGameDataAccessObject();

            // Create ViewModel and Presenter.
            CompareGamesViewModel viewModel =
                    new CompareGamesViewModel();

            CompareGamesPresenter presenter =
                    new CompareGamesPresenter(viewModel);

            // Create Interactor and Controller.
            CompareGamesInteractor interactor =
                    new CompareGamesInteractor(dataAccess, presenter);

            CompareGamesController controller =
                    new CompareGamesController(interactor);

            // Create View.
            CompareGamesView view =
                    new CompareGamesView(controller, viewModel);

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

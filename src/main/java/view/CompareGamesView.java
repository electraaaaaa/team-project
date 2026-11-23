
package view;

import entity.Banner;
import entity.Game;
import interface_adapter.compare_games.CompareGamesController;
import interface_adapter.compare_games.CompareGamesViewModel;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Map;

/**
 * Swing view for comparing pity probabilities across games.
 */
public class CompareGamesView extends JPanel
        implements PropertyChangeListener {

    private final CompareGamesController controller;
    private final CompareGamesViewModel viewModel;

    private final String[] games = {
            "Genshin Impact",
            "Honkai: Star Rail"
    };

    private final JComboBox<String> game1Box =
            new JComboBox<>(games);

    private final JComboBox<String> game2Box =
            new JComboBox<>(games);

    // Banner selections for each game.
    private final JComboBox<Banner> banner1Box =
            new JComboBox<>();

    private final JComboBox<Banner> banner2Box =
            new JComboBox<>();

    private final JTextField pullsField = new JTextField("50");
    private final JTextField pity1Field = new JTextField("0");
    private final JTextField pity2Field = new JTextField("0");

    private final JLabel result1 = new JLabel("Game 1: --");
    private final JLabel result2 = new JLabel("Game 2: --");
    private final JLabel errorLabel = new JLabel(" ");

    public CompareGamesView(CompareGamesController controller,
                            CompareGamesViewModel viewModel,
                            Map<String, Game> gameData) {

        this.controller = controller;
        this.viewModel = viewModel;

        viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10, 10));

        // Select different games by default.
        game2Box.setSelectedIndex(1);

        // Display banner names instead of Banner object references.
        DefaultListCellRenderer bannerRenderer =
                new DefaultListCellRenderer() {
                    @Override
                    public Component getListCellRendererComponent(
                            JList<?> list, Object value, int index,
                            boolean isSelected, boolean cellHasFocus) {

                        super.getListCellRendererComponent(
                                list, value, index,
                                isSelected, cellHasFocus);

                        if (value instanceof Banner) {
                            setText(((Banner) value).getName());
                        }

                        return this;
                    }
                };

        banner1Box.setRenderer(bannerRenderer);
        banner2Box.setRenderer(bannerRenderer);

        // Update banners when a different game is selected.
        game1Box.addActionListener(event ->
                updateBanners(game1Box, banner1Box, gameData));

        game2Box.addActionListener(event ->
                updateBanners(game2Box, banner2Box, gameData));

        // Load initial banners for both games.
        updateBanners(game1Box, banner1Box, gameData);
        updateBanners(game2Box, banner2Box, gameData);

        // Input fields.
        JPanel inputPanel = new JPanel(
                new GridLayout(7, 2, 10, 10));

        inputPanel.add(new JLabel("Game 1:"));
        inputPanel.add(game1Box);

        inputPanel.add(new JLabel("Game 1 banner:"));
        inputPanel.add(banner1Box);

        inputPanel.add(new JLabel("Game 2:"));
        inputPanel.add(game2Box);

        inputPanel.add(new JLabel("Game 2 banner:"));
        inputPanel.add(banner2Box);

        inputPanel.add(new JLabel("Number of future pulls:"));
        inputPanel.add(pullsField);

        inputPanel.add(new JLabel("Game 1 current pity:"));
        inputPanel.add(pity1Field);

        inputPanel.add(new JLabel("Game 2 current pity:"));
        inputPanel.add(pity2Field);

        // Compare button.
        JButton compareButton = new JButton("Compare");
        compareButton.addActionListener(event -> compareGames());

        // Results panel.
        JPanel resultsPanel = new JPanel(
                new GridLayout(2, 1, 10, 10));

        resultsPanel.add(result1);
        resultsPanel.add(result2);

        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10));

        bottomPanel.add(compareButton, BorderLayout.NORTH);
        bottomPanel.add(resultsPanel, BorderLayout.CENTER);
        bottomPanel.add(errorLabel, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);
    }

    /**
     * Updates the available banners for the selected game.
     */
    private void updateBanners(
            JComboBox<String> gameBox,
            JComboBox<Banner> bannerBox,
            Map<String, Game> gameData) {

        bannerBox.removeAllItems();

        String gameName = (String) gameBox.getSelectedItem();
        Game selectedGame = gameData.get(gameName);

        if (selectedGame != null) {
            for (Banner banner : selectedGame.getAllBanners()) {
                bannerBox.addItem(banner);
            }
        }
    }

    /**
     * Called when the player clicks Compare.
     */
    private void compareGames() {
        try {
            String game1 = (String) game1Box.getSelectedItem();
            String game2 = (String) game2Box.getSelectedItem();

            int pulls = Integer.parseInt(
                    pullsField.getText().trim());

            int pity1 = Integer.parseInt(
                    pity1Field.getText().trim());

            int pity2 = Integer.parseInt(
                    pity2Field.getText().trim());

            // Get the two selected banners.
            Banner banner1 =
                    (Banner) banner1Box.getSelectedItem();

            Banner banner2 =
                    (Banner) banner2Box.getSelectedItem();

            // Check that banners have been selected.
            if (banner1 == null || banner2 == null) {
                throw new IllegalArgumentException(
                        "Please select a banner for each game.");
            }

            // Pass banner IDs to the controller.
            controller.execute(
                    game1, game2, pulls, pity1, pity2,
                    banner1.getId(), banner2.getId()
            );

            errorLabel.setText(" ");

        } catch (NumberFormatException exception) {
            errorLabel.setText(
                    "Please enter valid whole numbers.");

        } catch (IllegalArgumentException exception) {
            errorLabel.setText(exception.getMessage());
        }
    }

    /**
     * Updates the GUI when the ViewModel changes.
     */
    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if ("results".equals(event.getPropertyName())) {

            result1.setText(viewModel.getGame1() + ": "
                    + viewModel.getProbability1());

            result2.setText(viewModel.getGame2() + ": "
                    + viewModel.getProbability2());
        }
    }
}

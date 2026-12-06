package view;

import interface_adapter.compare_games.CompareGamesController;
import interface_adapter.compare_games.CompareGamesViewModel;
import interface_adapter.session.InputSnapshotProvider;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.HashMap;
import java.util.Map;

/**
 * Swing view for comparing pity probabilities across games.
 */
public class CompareGamesView extends JPanel
        implements PropertyChangeListener, InputSnapshotProvider {

    private final CompareGamesController controller;
    private final CompareGamesViewModel viewModel;

    private final String[] games = {
            "Genshin Impact",
            "Honkai: Star Rail"
    };

    private final String[] bannerTypes = {
            "Character",
            "Weapon",
            "Standard"
    };

    private final JComboBox<String> game1Box =
            new JComboBox<>(games);

    private final JComboBox<String> game2Box =
            new JComboBox<>(games);

    // Banner type selections for each game.
    private final JComboBox<String> banner1Box =
            new JComboBox<>(bannerTypes);

    private final JComboBox<String> banner2Box =
            new JComboBox<>(bannerTypes);

    private final JTextField pullsField = new JTextField("50");
    private final JTextField pity1Field = new JTextField("0");
    private final JTextField pity2Field = new JTextField("0");

    private final JLabel result1 = new JLabel("Game 1: --");
    private final JLabel result2 = new JLabel("Game 2: --");
    private final JLabel errorLabel = new JLabel(" ");

    public CompareGamesView(CompareGamesController controller,
                            CompareGamesViewModel viewModel) {

        this.controller = controller;
        this.viewModel = viewModel;

        viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10, 10));

        // Select different games by default.
        game2Box.setSelectedIndex(1);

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
     * Called when the player clicks Compare.
     */
    private void compareGames() {
        try {
            String game1 = (String) game1Box.getSelectedItem();
            String game2 = (String) game2Box.getSelectedItem();

            // Get selected banner types.
            String banner1 = (String) banner1Box.getSelectedItem();
            String banner2 = (String) banner2Box.getSelectedItem();

            int pulls = Integer.parseInt(
                    pullsField.getText().trim());

            int pity1 = Integer.parseInt(
                    pity1Field.getText().trim());

            int pity2 = Integer.parseInt(
                    pity2Field.getText().trim());

            // Check that banners have been selected.
            if (banner1 == null || banner2 == null) {
                throw new IllegalArgumentException(
                        "Please select a banner type for each game.");
            }

            // Pass banner types to the controller.
            controller.execute(
                    game1, game2,
                    banner1, banner2,
                    pulls, pity1, pity2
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

    @Override
    public Map<String, String> captureInputs() {
        final Map<String, String> inputs = new HashMap<>();
        inputs.put("game1", (String) game1Box.getSelectedItem());
        inputs.put("game2", (String) game2Box.getSelectedItem());
        inputs.put("banner1", (String) banner1Box.getSelectedItem());
        inputs.put("banner2", (String) banner2Box.getSelectedItem());
        inputs.put("pulls", pullsField.getText());
        inputs.put("pity1", pity1Field.getText());
        inputs.put("pity2", pity2Field.getText());
        return inputs;
    }

    @Override
    public void restoreInputs(Map<String, String> inputs) {
        if (inputs.get("game1") != null) {
            game1Box.setSelectedItem(inputs.get("game1"));
        }
        if (inputs.get("game2") != null) {
            game2Box.setSelectedItem(inputs.get("game2"));
        }
        if (inputs.get("banner1") != null) {
            banner1Box.setSelectedItem(inputs.get("banner1"));
        }
        if (inputs.get("banner2") != null) {
            banner2Box.setSelectedItem(inputs.get("banner2"));
        }
        if (inputs.get("pulls") != null) {
            pullsField.setText(inputs.get("pulls"));
        }
        if (inputs.get("pity1") != null) {
            pity1Field.setText(inputs.get("pity1"));
        }
        if (inputs.get("pity2") != null) {
            pity2Field.setText(inputs.get("pity2"));
        }
    }
}

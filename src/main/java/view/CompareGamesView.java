
package view;

import interface_adapter.compare_games.CompareGamesController;
import interface_adapter.compare_games.CompareGamesViewModel;
import interface_adapter.compare_games.CompareGamesViewModelListener;
import interface_adapter.session.InputSnapshotProvider;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * Swing view for comparing pity probabilities across games.
 */
public class CompareGamesView extends JPanel
        implements CompareGamesViewModelListener,
        InputSnapshotProvider, ActionListener {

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

    // Compare and cost conversion buttons.
    private final JButton compareButton =
            new JButton("Compare");

    private final JButton costGame1Button =
            new JButton("Convert Game 1 to Cost");

    private final JButton costGame2Button =
            new JButton("Convert Game 2 to Cost");

    // Callback for transferring game and pulls to Pull Cost.
    private BiConsumer<String, Integer> convertToCostAction;

    // Inputs from the most recent successful comparison.
    private String lastGame1;
    private String lastGame2;
    private int lastPulls;

    public CompareGamesView(CompareGamesController controller,
                            CompareGamesViewModel viewModel) {

        this.controller = controller;
        this.viewModel = viewModel;

        // Register the custom ViewModel listener.
        viewModel.addListener(this);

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

        // Register button listeners.
        compareButton.addActionListener(this);
        costGame1Button.addActionListener(this);
        costGame2Button.addActionListener(this);

        // Hide cost buttons until a calculation succeeds.
        costGame1Button.setVisible(false);
        costGame2Button.setVisible(false);

        // Results panel.
        JPanel resultsPanel = new JPanel(
                new GridLayout(2, 1, 10, 10));

        resultsPanel.add(result1);
        resultsPanel.add(result2);

        // Panel for cost conversion buttons.
        JPanel costPanel = new JPanel(new FlowLayout());

        costPanel.add(costGame1Button);
        costPanel.add(costGame2Button);

        // Combine probability results and cost buttons.
        JPanel resultsWithCost = new JPanel(
                new BorderLayout(10, 10));

        resultsWithCost.add(resultsPanel, BorderLayout.NORTH);
        resultsWithCost.add(costPanel, BorderLayout.CENTER);

        // Bottom panel.
        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10));

        bottomPanel.add(compareButton, BorderLayout.NORTH);
        bottomPanel.add(resultsWithCost, BorderLayout.CENTER);
        bottomPanel.add(errorLabel, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);
    }

    /**
     * Handles button clicks.
     */
    @Override
    public void actionPerformed(ActionEvent event) {

        if (event.getSource() == compareButton) {
            compareGames();
        }
        else if (event.getSource() == costGame1Button) {
            if (convertToCostAction != null) {
                convertToCostAction.accept(lastGame1, lastPulls);
            }
        }
        else if (event.getSource() == costGame2Button) {
            if (convertToCostAction != null) {
                convertToCostAction.accept(lastGame2, lastPulls);
            }
        }
    }

    /**
     * Called when the player clicks Compare.
     */
    private void compareGames() {

        // Hide cost buttons when starting a new comparison.
        costGame1Button.setVisible(false);
        costGame2Button.setVisible(false);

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

            // Check that banner types have been selected.
            if (banner1 == null || banner2 == null) {
                throw new IllegalArgumentException(
                        "Please select a banner type for each game.");
            }

            // Pass inputs to the controller.
            controller.execute(
                    game1, game2,
                    banner1, banner2,
                    pulls, pity1, pity2
            );

            // Save inputs from the successful comparison.
            lastGame1 = game1;
            lastGame2 = game2;
            lastPulls = pulls;

            // Display the cost conversion buttons.
            costGame1Button.setVisible(true);
            costGame2Button.setVisible(true);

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
    public void onResultsChanged() {
        result1.setText(viewModel.getGame1() + ": "
                + viewModel.getProbability1());

        result2.setText(viewModel.getGame2() + ": "
                + viewModel.getProbability2());
    }

    /**
     * Connects Compare Games to the existing Cost Conversion view.
     */
    public void setConvertToCostAction(
            BiConsumer<String, Integer> action) {
        this.convertToCostAction = action;
    }

    /**
     * Captures the current inputs and results.
     */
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
        inputs.put("result1", result1.getText());
        inputs.put("result2", result2.getText());

        return inputs;
    }

    /**
     * Restores previously saved inputs and results.
     */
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
        if (inputs.get("result1") != null) {
            result1.setText(inputs.get("result1"));
        }
        if (inputs.get("result2") != null) {
            result2.setText(inputs.get("result2"));
        }
    }
}

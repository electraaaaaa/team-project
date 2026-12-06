package view;

import interface_adapter.calculate_probability.ProbabilityController;
import interface_adapter.calculate_probability.ProbabilityState;
import interface_adapter.calculate_probability.ProbabilityViewModel;
import interface_adapter.calculate_probability.ProbabilityViewModelListener;
import interface_adapter.session.InputSnapshotProvider;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;

/** The View for when the player calculates their pull probability. */
public class ProbabilityView extends JPanel
    implements ProbabilityViewModelListener, InputSnapshotProvider {

  private final ProbabilityViewModel probabilityViewModel;
  private ProbabilityController probabilityController;

  private final JComboBox<String> gameInputField;
  private final JComboBox<String> bannerTypeInputField;
  private final JTextField pityInputField = new JTextField("0", 10);
  private final JTextField pullsInputField = new JTextField("10", 10);
  private final JButton calculateButton = new JButton("Calculate");
  private final JButton convertToCostButton = new JButton("Convert to Cost");
  private Runnable convertToCostAction;

  private final JLabel probabilityLabel = new JLabel(" ");
  private final JLabel guaranteeLabel = new JLabel(" ");
  private final JLabel errorLabel = new JLabel(" ");
  private final JLabel bannerDescriptionLabel = new JLabel(" ");

  /**
   * Instantiates a new Probability view.
   *
   * @param probabilityViewModel the probability view model
   * @param gameNames the game names
   * @param bannerTypes the banner types
   */
  public ProbabilityView(
      ProbabilityViewModel probabilityViewModel, List<String> gameNames, List<String> bannerTypes) {
    this.probabilityViewModel = probabilityViewModel;
    this.probabilityViewModel.addListener(this);

    gameInputField = new JComboBox<>(gameNames.toArray(new String[0]));
    bannerTypeInputField = new JComboBox<>(bannerTypes.toArray(new String[0]));

    final JLabel title = new JLabel("Calculate Pull Probability");
    title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    final JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
    form.add(new JLabel("Game"));
    form.add(gameInputField);
    form.add(new JLabel("Banner type"));
    form.add(bannerTypeInputField);
    form.add(new JLabel(""));
    form.add(bannerDescriptionLabel);
    form.add(new JLabel("Current pity (pulls since last 5-star)"));
    form.add(pityInputField);
    form.add(new JLabel("Number of planned pulls"));
    form.add(pullsInputField);

    bannerDescriptionLabel.setForeground(Color.GRAY);
    bannerDescriptionLabel.setVerticalAlignment(SwingConstants.TOP);
    gameInputField.addActionListener(evt -> updateBannerDescription());
    bannerTypeInputField.addActionListener(evt -> updateBannerDescription());
    updateBannerDescription();

    calculateButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    calculateButton.addActionListener(
        evt ->
            probabilityController.execute(
                getSelectedGame(),
                (String) bannerTypeInputField.getSelectedItem(),
                pityInputField.getText(),
                getPlannedPulls()));

    convertToCostButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    convertToCostButton.setVisible(false);
    convertToCostButton.addActionListener(evt -> convertToCostAction.run());
    probabilityLabel.setFont(probabilityLabel.getFont().deriveFont(Font.BOLD, 28f));
    probabilityLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    guaranteeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    errorLabel.setForeground(Color.RED);
    errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    this.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
    this.add(title);
    this.add(Box.createVerticalStrut(12));
    this.add(form);
    this.add(Box.createVerticalStrut(12));
    this.add(calculateButton);
    this.add(Box.createVerticalStrut(12));
    this.add(probabilityLabel);
    this.add(guaranteeLabel);
    this.add(errorLabel);
    this.add(convertToCostButton);
  }

  @Override
  public void stateChanged() {
    final ProbabilityState state = probabilityViewModel.getState();
    probabilityLabel.setText(orBlank(state.getProbabilityText()));
    guaranteeLabel.setText(orBlank(state.getGuaranteeMessage()));
    errorLabel.setText(orBlank(state.getErrorMessage()));
    convertToCostButton.setVisible(
        convertToCostAction != null && !state.getProbabilityText().isEmpty());
  }

  /**
   * Gets view name.
   *
   * @return the view name
   */
  public String getViewName() {
    return ProbabilityViewModel.VIEW_NAME;
  }

  /**
   * Sets probability controller.
   *
   * @param probabilityController the probability controller
   */
  public void setProbabilityController(ProbabilityController probabilityController) {
    this.probabilityController = probabilityController;
  }

  /**
   * Sets convert to cost action.
   *
   * @param action the action
   */
  public void setConvertToCostAction(Runnable action) {
    this.convertToCostAction = action;
  }

  /**
   * Gets selected game.
   *
   * @return the selected game
   */
  public String getSelectedGame() {
    return (String) gameInputField.getSelectedItem();
  }

  /**
   * Gets planned pulls.
   *
   * @return the planned pulls
   */
  public String getPlannedPulls() {
    return pullsInputField.getText();
  }

  /**
   * empty label collapses, so use a space instead.
   *
   * @param text text of a space
   * @return a text with a space if empty
   */
  private static String orBlank(String text) {
    return text.isEmpty() ? " " : text;
  }

  /**
   * Shows a short note on what the selected banner is, for players who don't know the banner types.
   */
  private void updateBannerDescription() {
    final String game = (String) gameInputField.getSelectedItem();
    final String bannerType = (String) bannerTypeInputField.getSelectedItem();
    // star rail calls its weapons light cones
    final String weapons = "Honkai: Star Rail".equals(game) ? "Light Cones" : "weapons";

    final String description;
    if ("Character".equals(bannerType)) {
      description = "Limited-time banner for a featured 5-star character.";
    } else if ("Weapon".equals(bannerType)) {
      description = "Limited-time banner for featured 5-star " + weapons + ".";
    } else if ("Standard".equals(bannerType)) {
      description = "Permanent banner with the standard 5-star characters and " + weapons + ".";
    } else {
      description = " ";
    }
    // html so long descriptions wrap inside the cell
    bannerDescriptionLabel.setText("<html>" + description + "</html>");
  }

  @Override
  public Map<String, String> captureInputs() {
    final Map<String, String> inputs = new HashMap<>();
    inputs.put("game", getSelectedGame());
    inputs.put("bannerType", (String) bannerTypeInputField.getSelectedItem());
    inputs.put("pity", pityInputField.getText());
    inputs.put("pulls", pullsInputField.getText());
    return inputs;
  }

  @Override
  public void restoreInputs(Map<String, String> inputs) {
    if (inputs.get("game") != null) {
      gameInputField.setSelectedItem(inputs.get("game"));
    }
    if (inputs.get("bannerType") != null) {
      bannerTypeInputField.setSelectedItem(inputs.get("bannerType"));
    }
    if (inputs.get("pity") != null) {
      pityInputField.setText(inputs.get("pity"));
    }
    if (inputs.get("pulls") != null) {
      pullsInputField.setText(inputs.get("pulls"));
    }
  }
}

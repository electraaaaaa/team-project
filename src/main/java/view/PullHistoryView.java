package view;

import entity.Collectable;
import entity.Game;
import entity.PullHistory;
import interface_adapter.pull_history.GamePullHistoryState;
import interface_adapter.pull_history.PullHistoryController;
import interface_adapter.pull_history.PullHistoryState;
import interface_adapter.pull_history.PullHistoryViewModel;
import interface_adapter.pull_history.PullHistoryViewModelListener;
import interface_adapter.session.InputSnapshotProvider;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicProgressBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The View for the Pull History Use Case.
 */
public class PullHistoryView extends JPanel
        implements ActionListener, PullHistoryViewModelListener, InputSnapshotProvider {

    private static final int COST_PER_PULL = 160;

    private static final Color BACKGROUND = new Color(243, 245, 249);
    private static final Color BORDER = new Color(226, 232, 240);
    private static final Color TEXT_COLOR = new Color(30, 41, 59);
    private static final Color SECONDARY_TEXT = new Color(100, 116, 139);
    private static final Color PRIMARY = new Color(37, 99, 235);
    private static final Color SUCCESS = new Color(22, 163, 74); // Green!
    private static final Color ERROR = new Color(220, 38, 38); // Red for error

    private final PullHistoryViewModel pullHistoryViewModel;

    private final CardLayout cardLayout = new CardLayout();

    private PullHistoryController pullHistoryController = null;


    private final JTabbedPane tabbedPane = new JTabbedPane();

    // one for each game
    private final Map<String, JTextField> urlFields = new HashMap<>();
    private final Map<String, JLabel> statusLabels = new HashMap<>(); // for the status of importing pulls
    private final Map<String, Game> games = new HashMap<>();
    private final Map<String, JButton> importButtons = new HashMap<>();
    private final Map<String, JTabbedPane> bannerTabs = new HashMap<>();
    private final Map<String, JLabel> imageLabels = new HashMap<>();
    private final Map<String, JProgressBar> loadingBars = new HashMap<>();

    // one for each banner
    private final Map<String, JLabel> totalPullsLabels = new HashMap<>();
    private final Map<String, JLabel> currencyLabels = new HashMap<>();
    private final Map<String, JLabel> pityLabels = new HashMap<>();
    private final Map<String, DefaultTableModel> tableModels = new HashMap<>();
    private final ImageIcon loadingIcon = loadIcon("loading.png");
    private final ImageIcon successIcon = loadIcon("success.png");
    private final ImageIcon errorIcon = loadIcon("fail.png");

    public PullHistoryView(
            List<Game> games,
            PullHistoryViewModel pullHistoryViewModel) {

        this.pullHistoryViewModel = pullHistoryViewModel;
        pullHistoryViewModel.addListener(this);

        for (Game game : games) {
            createGameTab(game);
        }

        this.setLayout(new BorderLayout());
        this.setBackground(BACKGROUND);
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 15)); // make the font nicer for the tabs
        this.add(tabbedPane, BorderLayout.CENTER);
    }

    public void setPullHistoryController(PullHistoryController controller) {
        this.pullHistoryController = controller;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {

        for (String gameName : importButtons.keySet()) {

            if (evt.getSource().equals(importButtons.get(gameName))) {

                // Retrieve the URL entered for this game.
                String warpHistoryUrl =
                        urlFields.get(gameName).getText().trim();

                // Retrieve the corresponding Game entity.
                Game game = games.get(gameName);

                // show loading icons/text
                showLoading(gameName);

                new SwingWorker<Void, Void>() {
                    @Override // we need a swing worker to work in the background so that we don't freeze
                    protected Void doInBackground() { // the application when the importing is working
                        // Execute the use case through the Controller.
                        pullHistoryController.execute(game, warpHistoryUrl);
                        return null;
                    }

                    @Override // also when the worker's done, we need to hide the loading icons
                    protected void done() {
                        hideLoading(gameName);
                    }
                }.execute();

                break;
            }
        }
    }



    @Override
    public void stateChanged() {
        // if we're running one of the background workers, invoke the state change after it's done
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::stateChanged);
            return;
        }
        // Retrieve the states of all games.
        for (GamePullHistoryState gameState : pullHistoryViewModel.getStates()) {

            String gameName = gameState.getGameName();

            // Find the corresponding history display.
            JTabbedPane tabsForGame = bannerTabs.get(gameName);
            JLabel status = statusLabels.get(gameName);
            JLabel picture = imageLabels.get(gameName);

            if (tabsForGame == null || status == null) {
                continue;
            }

            // Display text in red for errors, green for success, empty if nothing's happened.
            if (!gameState.getErrorMessage().isEmpty()) {
                status.setForeground(ERROR);
                status.setText("Error: " + gameState.getErrorMessage());
                picture.setIcon(errorIcon);
            } else if (!gameState.getPullHistories().isEmpty()){
                status.setForeground(SUCCESS);
                status.setText("Pull data successfully loaded!");
                picture.setIcon(successIcon);
            } else {
                status.setText("");// set to nothing
            }

            // create one tab per banner type
            for (PullHistoryState bannerType: gameState.getPullHistories()) {
                String key = key(gameName, bannerType.getType());

                if(!tableModels.containsKey(key)) {
                    tabsForGame.addTab(bannerType.getType(), createBannerPanel(key));
                }

                fillBanner(key, bannerType);
            }

        }
    }

    // puts numbers and pull rows for one banner into the screen
    private void fillBanner(String key, PullHistoryState banner) {
        String totalPulls = banner.getTotalPulls();
        totalPullsLabels.get(key).setText(totalPulls); // set the total pulls
        String cost = String.valueOf(Integer.parseInt(totalPulls) * COST_PER_PULL);
        currencyLabels.get(key).setText(cost); // set the currency
        pityLabels.get(key).setText(String.valueOf(banner.getCurrentPity()));

        DefaultTableModel model = tableModels.get(key);
        model.setRowCount(0);

        List<Collectable> pulls = banner.getPulls();
        List<Integer> pities = banner.getPities();

        for (int i = 0; i < pulls.size(); i++) {
            model.addRow(new Object[]{
              pulls.size() - i,       // newest pull gets the biggest number
              pulls.get(i).getName(),
              pities.get(i)
            });
        }
    }

    private String key(String gameName, String bannerType) {
        return gameName + "|" + bannerType;
    }

    // create banner screen
    private JPanel createBannerPanel(String key) {
        JLabel totalPulls = statValue();
        JLabel currencySpent = statValue();
        JLabel currentPity = statValue();

        DefaultTableModel model = // set the headers of the table here
          new DefaultTableModel(new String[]{"#", "Collectable", "Pity"}, 0) {
            @Override
              public boolean isCellEditable(int row, int col) {
                return false;
            }
          };

        // save the labels so that fillBanner can use them later
        totalPullsLabels.put(key, totalPulls);
        currencyLabels.put(key, currencySpent);
        pityLabels.put(key, currentPity);
        tableModels.put(key, model);

        // three stats listed
        JPanel stats = new JPanel(new GridLayout(1, 3, 16, 0));
        stats.setOpaque(false);
        stats.add(statBox("Total Pulls", totalPulls));
        stats.add(statBox("Currency Spent", currencySpent));
        stats.add(statBox("Current Pity", currentPity));

        // stylized table
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setForeground(TEXT_COLOR);
        table.setGridColor(BORDER);
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(TEXT_COLOR);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(BACKGROUND);
        table.getTableHeader().setForeground(SECONDARY_TEXT);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        panel.add(stats, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JLabel statValue() {
        JLabel label = new JLabel("0"); // set placeholder to 0
        label.setFont(new Font("SansSerif", Font.BOLD, 26));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JPanel statBox(String caption, JLabel value) {
        JPanel box = new JPanel(new BorderLayout(0, 4));
        box.setBackground(BACKGROUND);
        box.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel captionLabel = new JLabel(caption);
        captionLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        captionLabel.setForeground(SECONDARY_TEXT);

        box.add(captionLabel, BorderLayout.NORTH);
        box.add(value, BorderLayout.CENTER);
        return box;
    }

    private void createGameTab(Game game) {

        String gameName = game.getName();
        games.put(gameName, game);
        // Create the components.

        // set the title, subtitle and label
        JLabel title = new JLabel("Pull History");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(TEXT_COLOR);

        JLabel subtitle = new JLabel("Paste your " +gameName+ " link to import your pulls!" );
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        subtitle.setForeground(SECONDARY_TEXT);

        JLabel fieldLabel = new JLabel("Please paste the link");
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        fieldLabel.setForeground(TEXT_COLOR);

        // Link box
        JTextField urlField = new JTextField();
        urlField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        urlField.setBorder(BorderFactory.createCompoundBorder(
          BorderFactory.createLineBorder(new Color(148, 163, 184)),
          BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        final JTextArea historyArea = new JTextArea(15, 40);
        historyArea.setEditable(false);

        // Blue Import button (BasicButtonUI removes the default gradient)
        JButton importButton = new JButton("Import");
        importButton.setUI(new BasicButtonUI());
        importButton.setOpaque(true);
        importButton.setBackground(PRIMARY);
        importButton.setForeground(Color.WHITE);
        importButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        importButton.setFocusPainted(false);
        importButton.setBorder(BorderFactory.createEmptyBorder(12, 26, 12, 26));
        importButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Status message under the link box
        JLabel status = new JLabel(" ");
        status.setFont(new Font("SansSerif", Font.BOLD, 14));

        // create picture label
        JLabel picture = new JLabel();
        imageLabels.put(gameName, picture);

        picture.setHorizontalAlignment(SwingConstants.CENTER);
        status.setHorizontalAlignment(SwingConstants.CENTER);

        // The loading bar (hidden until an import starts)
        JProgressBar loadingBar = new JProgressBar();
        loadingBar.setUI(new BasicProgressBarUI());
        loadingBar.setBorderPainted(false);
        loadingBar.setForeground(new Color(147, 197, 253));
        loadingBar.setBackground(new Color(238, 242, 247));
        loadingBar.setPreferredSize(new Dimension(320, 10));
        loadingBar.setVisible(false);
        loadingBars.put(gameName, loadingBar);

        JPanel barHolder = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        barHolder.setOpaque(false);
        barHolder.add(loadingBar);

        JPanel textAndBar = new JPanel(new BorderLayout(0, 8));
        textAndBar.setOpaque(false);
        textAndBar.add(status, BorderLayout.NORTH);
        textAndBar.add(barHolder, BorderLayout.SOUTH);

        // status has it's own panel :D
        JPanel statusPanel = new JPanel(new BorderLayout(0, 4));
        statusPanel.setOpaque(false);
        statusPanel.add(textAndBar, BorderLayout.NORTH);
        statusPanel.add(picture, BorderLayout.SOUTH);

        // Banner tabs (filled in later by stateChanged)
        JTabbedPane tabsForGame = new JTabbedPane();
        tabsForGame.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Store the components for later access.
        urlFields.put(gameName, urlField);
        statusLabels.put(gameName, status);
        bannerTabs.put(gameName, tabsForGame);
        importButtons.put(gameName, importButton);

        // Link box and button side by side
        JPanel inputRow = new JPanel(new BorderLayout(10, 0));
        inputRow.setOpaque(false);
        inputRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        inputRow.add(urlField, BorderLayout.CENTER);
        inputRow.add(importButton, BorderLayout.EAST);

        // Stack everything on top
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        for (JComponent c : new JComponent[]{title, subtitle, fieldLabel, inputRow, statusPanel}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);
        header.add(Box.createVerticalStrut(22));
        header.add(fieldLabel);
        header.add(Box.createVerticalStrut(8));
        header.add(inputRow);
        header.add(Box.createVerticalStrut(12));
        header.add(statusPanel);

        // white card with a thin border and padding
        JPanel card = new JPanel(new BorderLayout(0, 14));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
          BorderFactory.createLineBorder(BORDER),
          BorderFactory.createEmptyBorder(32, 32, 32, 32)));
        card.add(header, BorderLayout.NORTH);
        card.add(tabsForGame, BorderLayout.CENTER);

        // Gray page that holds the card
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        page.add(card, BorderLayout.CENTER);

        importButton.addActionListener(this);
        tabbedPane.addTab(gameName, page);

    }

    private ImageIcon loadIcon(String filename) {
        java.net.URL url = getClass().getResource("/images/" + filename);
        if (url == null) {
            return null;
        }
        ImageIcon original = new ImageIcon(url);
        int height = 120;
        int width = original.getIconWidth() * height / original.getIconHeight();
        Image scaled = original.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private void showLoading(String gameName) {
        JLabel status = statusLabels.get(gameName);
        status.setForeground(SECONDARY_TEXT);
        status.setText("Loading pull data...");
        imageLabels.get(gameName).setIcon(loadingIcon);

        JProgressBar bar = loadingBars.get(gameName);
        bar.setVisible(true); // make the bar visible
        bar.setIndeterminate(true); // make it "load"

        importButtons.get(gameName).setEnabled(false);
    }

    private void hideLoading(String gameName) {
        JProgressBar bar = loadingBars.get(gameName);
        bar.setIndeterminate(false);
        bar.setVisible(false); // set the bar invisible

        importButtons.get(gameName).setEnabled(true);
    }

    @Override
    public Map<String, String> captureInputs() {
        final Map<String, String> inputs = new HashMap<>();
        for (Map.Entry<String, JTextField> entry : urlFields.entrySet()) {
            inputs.put(entry.getKey(), entry.getValue().getText());
        }
        return inputs;
    }

    @Override
    public void restoreInputs(Map<String, String> inputs) {
        for (Map.Entry<String, String> entry : inputs.entrySet()) {
            final JTextField field = urlFields.get(entry.getKey());
            if (field != null && entry.getValue() != null) {
                field.setText(entry.getValue());
            }
        }
    }
}

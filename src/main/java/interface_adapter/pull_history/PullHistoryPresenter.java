
package interface_adapter.pull_history;

import use_case.pull_history.PullHistoryOutputBoundary;
import use_case.pull_history.PullHistoryOutputData;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Presenter for the Pull History Use Case.
 */
public class PullHistoryPresenter implements PullHistoryOutputBoundary {

    private final PullHistoryViewModel viewModel;

    public PullHistoryPresenter(PullHistoryViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(PullHistoryOutputData outputData) {

        List<Map<String, Object>> gameHistories =
                outputData.getGamePullHistories();

        GamePullHistoryState gameState = new GamePullHistoryState();

        gameState.setGameName(outputData.getGame());

        List<PullHistoryState> pullHistoryStates = new ArrayList<>();

        for (Map<String, Object> history : gameHistories) {

            PullHistoryState pullHistoryState = new PullHistoryState();

            pullHistoryState.setType(history.get("type").toString());
            pullHistoryState.setTotalPulls(history.get("totalPulls").toString());
            pullHistoryState.setCurrentPity(history.get("currentPity").toString());

            pullHistoryState.setPulls((List<Map<String, Object>>) history.get("pulls"));
            pullHistoryState.setPities((List<Integer>) history.get("pities"));
            pullHistoryStates.add(pullHistoryState);
        }

        gameState.setPullHistories(pullHistoryStates);

        // Clear any previous error for this game.
        gameState.setErrorMessage("");

        viewModel.updateGameState(gameState);
        viewModel.fireStateChanged();
    }

    @Override
    public void prepareFailView(String game, String errorMessage) {

        GamePullHistoryState gameState = findGameState(game);

        if (gameState == null) {
            gameState = new GamePullHistoryState();
            gameState.setGameName(game);
        }

        // Preserve existing pull histories and update only the error.
        gameState.setErrorMessage(errorMessage);

        viewModel.updateGameState(gameState);
        viewModel.fireStateChanged();
    }

    /**
     * Finds the existing state for a game.
     *
     * @param game the game to find
     * @return the existing state, or null if none exists
     */
    private GamePullHistoryState findGameState(String game) {

        for (GamePullHistoryState state : viewModel.getStates()) {
            if (state.getGameName().equals(game)) {
                return state;
            }
        }

        return null;
    }
}

package use_case.pull_history;

import entity.GamePullHistories;
import entity.PullHistory;
import entity.Collectable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The Pull History Interactor.
 */
public class PullHistoryInteractor implements PullHistoryInputBoundary {

    private final Map<String, PullHistoryDataAccessInterface> pullHistoryDataAccessObjects;
    private final PullHistoryOutputBoundary pullHistoryPresenter;

    public PullHistoryInteractor(
            Map<String, PullHistoryDataAccessInterface> pullHistoryDataAccessObject,
            PullHistoryOutputBoundary pullHistoryPresenter) {

        this.pullHistoryDataAccessObjects = pullHistoryDataAccessObject;
        this.pullHistoryPresenter = pullHistoryPresenter;
    }

    @Override
    public void execute(PullHistoryInputData inputData) {

        try {
            String game = inputData.getGame();

            if (inputData.getGame() == null
                    || inputData.getGame().isBlank()) {

                pullHistoryPresenter.prepareFailView(
                        inputData.getGame(),
                        "Game cannot be empty."
                );
                return;
            }

            if (inputData.getWarpHistoryUrl() == null
                    || inputData.getWarpHistoryUrl().isBlank()) {

                pullHistoryPresenter.prepareFailView(
                        inputData.getGame(),
                        "Auth key cannot be empty."
                );
                return;
            }
            // get each pull history from each game with the pull history DAOs
            PullHistoryDataAccessInterface pullHistoryDAO = pullHistoryDataAccessObjects.get(game); // pick the right game
            GamePullHistories histories =
                    pullHistoryDAO.getGamePullHistory(
                            game,
                            inputData.getWarpHistoryUrl()
                    );

            // need to convert histories to a List of Maps of Strings to Objects!
           List<Map<String, Object>> convertedHistories = new ArrayList<>();

            for (PullHistory history : histories.getAllHistories().values()) {

                Map<String, Object> pullHistory = new HashMap<>();
                pullHistory.put("game", game);
                pullHistory.put("type", history.getType());
                pullHistory.put("totalPulls", history.getTotalPulls());
                pullHistory.put("currentPity", history.getCurrentPity());

                List<Map<String, Object>> pulls = new ArrayList<>();

                for (Collectable collectable : history.getPullList()) {
                    Map<String, Object> collectableAt = new HashMap<>();
                    collectableAt.put("name", collectable.getName());
                    collectableAt.put("rarity", collectable.getRarity());
                    collectableAt.put("type", collectable.getCollectableType());

                    pulls.add(collectableAt); // adds all the pulls
                }

                pullHistory.put("pulls", pulls);
                pullHistory.put("pities", history.getPityPerPull());

                convertedHistories.add(pullHistory);

            }


            PullHistoryOutputData outputData =
                    new PullHistoryOutputData(convertedHistories, game);

            pullHistoryPresenter.prepareSuccessView(outputData);

        }
        catch (RuntimeException exception) {
            pullHistoryPresenter.prepareFailView(
                    inputData.getGame(),
                    "Failed to import pull history: " + exception.getMessage()
            );
        }

    }
}

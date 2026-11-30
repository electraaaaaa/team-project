package use_case.pull_history;

import entity.Game;
import entity.GamePullHistories;
import entity.PullHistory;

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
            Game game = inputData.getGame();
            // get each pull history from each game with the pull history DAOs
            PullHistoryDataAccessInterface pullHistoryDAO = pullHistoryDataAccessObjects.get(game.getName());
            GamePullHistories histories =
                    pullHistoryDAO.getGamePullHistory(
                            game,
                            inputData.getWarpHistoryUrl()
                    );

            PullHistoryOutputData outputData =
                    new PullHistoryOutputData(histories);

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

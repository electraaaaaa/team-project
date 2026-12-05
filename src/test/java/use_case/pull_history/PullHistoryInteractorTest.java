package use_case.pull_history;
import entity.*;
import org.junit.jupiter.api.Test;
import use_case.cost_conversion.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PullHistoryInteractorTest {

    private static class OutputRecorder implements PullHistoryOutputBoundary {
        PullHistoryOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(PullHistoryOutputData data) {
            success = data;
        }

        @Override
        public void prepareFailView(String game, String error) {
            failure = error;
        }
    }

    @Test
    void successTest() {
        PullHistoryInputData inputData = new PullHistoryInputData("Honkai: Star Rail", "fake authkey URL");
        use_case.pull_history.PullHistoryInteractorTest.OutputRecorder presenter = new use_case.pull_history.PullHistoryInteractorTest.OutputRecorder();
        PullHistoryDataAccessInterface dao = new FakePullHistoryDAO();
        Map<String, PullHistoryDataAccessInterface>  daoMap = new HashMap<>();
        daoMap.put("Honkai: Star Rail", new FakePullHistoryDAO());

        PullHistoryInputBoundary interactor = new PullHistoryInteractor(daoMap
                , presenter);
        interactor.execute(inputData);

        List<Map<String, Object>> gameHistories = presenter.success.getGamePullHistories();
        Map<String, Object> gameHistory = gameHistories.get(0);

        String type = gameHistory.get("type").toString();
        String totalPulls = gameHistory.get("totalPulls").toString();
        String currentPity =  gameHistory.get("currentPity").toString();
        List<Map<String, Object>> pulls =
                (List<Map<String, Object>>) gameHistory.get("pulls");

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
        // test game name
        assertEquals("Honkai: Star Rail", presenter.success.getGame());
        // test general info on banner type
        assertEquals("Character", type);
        assertEquals("3", totalPulls);
        assertEquals("2", currentPity);
        // test the pulls and see if they get passed through
        assertEquals(3, pulls.size());
        assertEquals("Aventurine", pulls.get(0).get("name"));
        assertEquals(5, pulls.get(0).get("rarity"));
        assertEquals("Character", pulls.get(0).get("type"));
    }

    @Test
    void emptyLinkTest() {
        PullHistoryInputData inputData = new PullHistoryInputData("Honkai: Star Rail", "");
        use_case.pull_history.PullHistoryInteractorTest.OutputRecorder presenter = new use_case.pull_history.PullHistoryInteractorTest.OutputRecorder();
        PullHistoryDataAccessInterface dao = new FakePullHistoryDAO();
        Map<String, PullHistoryDataAccessInterface>  daoMap = new HashMap<>();
        daoMap.put("Honkai: Star Rail", new FakePullHistoryDAO());
        PullHistoryInputBoundary interactor = new PullHistoryInteractor(daoMap, presenter);
        interactor.execute(inputData);

        assertNull(presenter.success);
        assertEquals("Auth key cannot be empty.", presenter.failure);
    }

    @Test
    void emptyGameTest() {
        PullHistoryInputData inputData = new PullHistoryInputData("", "hi");
        use_case.pull_history.PullHistoryInteractorTest.OutputRecorder presenter = new use_case.pull_history.PullHistoryInteractorTest.OutputRecorder();
        PullHistoryDataAccessInterface dao = new FakePullHistoryDAO();
        Map<String, PullHistoryDataAccessInterface>  daoMap = new HashMap<>();
        daoMap.put("Honkai: Star Rail", new FakePullHistoryDAO());
        PullHistoryInputBoundary interactor = new PullHistoryInteractor(daoMap, presenter);
        interactor.execute(inputData);

        assertNull(presenter.success);
        assertEquals("Game cannot be empty.", presenter.failure);
    }

    private static class FakePullHistoryDAO implements PullHistoryDataAccessInterface {

        @Override
        public GamePullHistories getGamePullHistory(String game, String pullHistoryUrl) {
            Collectable collectable1 = new Collectable("Aventurine", "Character", 5);
            Collectable collectable2 = new Collectable("Luka", "Character", 4);
            Collectable collectable3 = new Collectable("Random Weapon", "Weapon", 3);

            PullHistory pullHistory = new PullHistory("Character", 3, 2, List.of(
                    collectable1, collectable2, collectable3
            ));

            Map<String, PullHistory> pullHistoryMap = new HashMap<>();
            pullHistoryMap.put("Character", pullHistory);

            return new GamePullHistories("Honkai: Star Rail", pullHistoryMap);
        }

    };
    }
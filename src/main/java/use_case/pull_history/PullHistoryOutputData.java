package use_case.pull_history;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The Output Data for the Pull History Use Case.
 */
public class PullHistoryOutputData {

    private final String game;
    private final List<Map<String, Object>> gamePullHistories;

    public PullHistoryOutputData(List<Map<String, Object>> gamePullHistories, String game) { // map of banner type to total pulls, current pity, pulls, and pities
        this.gamePullHistories = gamePullHistories;
        this.game = game;
    }

    public List<Map<String, Object>> getGamePullHistories() {
        return gamePullHistories;
    }

    public String getGame() { return this.game;}
}

package use_case.pull_history;

/**
 * The Input Data for the Pull History Use Case.
 */
public class PullHistoryInputData {

    private final String game;
    private final String warpHistoryUrl;

    public PullHistoryInputData(String game, String warpHistoryUrl) {
        this.game = game;
        this.warpHistoryUrl = warpHistoryUrl;
    }

    public String getGame() {
        return game;
    }

    public String getWarpHistoryUrl() {
        return warpHistoryUrl;
    }
}

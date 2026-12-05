package entity;

import java.util.HashMap;

public class GamePullHistoriesFactory {
    public GamePullHistories create(String game) {
        return new GamePullHistories(game, new HashMap<>());
    }
}

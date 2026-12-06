package entity;

import java.util.HashMap;

/** The type Game pull histories factory. */
public class GamePullHistoriesFactory {
  /**
   * Create game pull histories.
   *
   * @param game the game
   * @return the game pull histories
   */
  public GamePullHistories create(String game) {
    return new GamePullHistories(game, new HashMap<>());
  }
}

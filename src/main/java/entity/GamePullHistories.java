package entity;

import java.util.HashMap;
import java.util.Map;

/** The type Game pull histories. */
public class GamePullHistories {

  private final String game;
  private final Map<String, PullHistory> histories;

  /**
   * Instantiates a new Game pull histories.
   *
   * @param game the game
   * @param histories the histories
   */
  public GamePullHistories(String game, Map<String, PullHistory> histories) {
    this.game = game;
    this.histories = histories;
  }

  /**
   * Add history.
   *
   * @param history the history
   */
  public void addHistory(PullHistory history) {
    histories.put(history.getType(), history);
  }

  /**
   * Gets history.
   *
   * @param type the type
   * @return the history
   */
  public PullHistory getHistory(String type) {
    return histories.get(type);
  }

  /**
   * Gets all histories.
   *
   * @return the all histories
   */
  public Map<String, PullHistory> getAllHistories() {
    return new HashMap<>(histories);
  }

  /**
   * Gets game.
   *
   * @return the game
   */
  public String getGame() {
    return game;
  }
}

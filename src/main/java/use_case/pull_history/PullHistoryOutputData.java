package use_case.pull_history;

import java.util.List;
import java.util.Map;

/** The Output Data for the Pull History Use Case. */
public class PullHistoryOutputData {

  private final String game;
  private final List<Map<String, Object>> gamePullHistories;

  /**
   * Instantiates a new Pull history output data.
   *
   * @param gamePullHistories the game pull histories
   * @param game the game
   */
  public PullHistoryOutputData(
      List<Map<String, Object>> gamePullHistories,
      String game) { // map of banner type to total pulls, current pity, pulls, and pities
    this.gamePullHistories = gamePullHistories;
    this.game = game;
  }

  /**
   * Gets game pull histories.
   *
   * @return the game pull histories
   */
  public List<Map<String, Object>> getGamePullHistories() {
    return gamePullHistories;
  }

  /**
   * Gets game.
   *
   * @return the game
   */
  public String getGame() {
    return this.game;
  }
}

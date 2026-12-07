package use_case.pull_history;

/** The Input Data for the Pull History Use Case. */
public class PullHistoryInputData {

  private final String game;
  private final String warpHistoryUrl;

  /**
   * Instantiates a new Pull history input data.
   *
   * @param game the game
   * @param warpHistoryUrl the warp history url
   */
  public PullHistoryInputData(String game, String warpHistoryUrl) {
    this.game = game;
    this.warpHistoryUrl = warpHistoryUrl;
  }

  /**
   * Gets game.
   *
   * @return the game
   */
  public String getGame() {
    return game;
  }

  /**
   * Gets warp history url.
   *
   * @return the warp history url
   */
  public String getWarpHistoryUrl() {
    return warpHistoryUrl;
  }
}

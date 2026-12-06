package entity;

import java.util.Date;

/** The type Pull factory. */
public class PullFactory {
  /**
   * Create pull.
   *
   * @param game the game
   * @param cost the cost
   * @param rate the rate
   * @param bannerType the banner type
   * @param timeStamp the time stamp
   * @return the pull
   */
  public Pull create(Game game, float cost, float rate, Banner bannerType, Date timeStamp) {
    return new Pull(game, cost, rate, bannerType, timeStamp);
  }
}

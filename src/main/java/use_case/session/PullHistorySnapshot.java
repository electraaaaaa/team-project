package use_case.session;

import java.util.List;
import java.util.Map;

/** The type Pull history snapshot. */
public class PullHistorySnapshot {
  /** Game name -> text in that game's link box. */
  private final Map<String, String> inputs;

  private final List<GameHistorySnapshot> games;

  /**
   * Instantiates a new Pull history snapshot.
   *
   * @param inputs the inputs
   * @param games the games
   */
  public PullHistorySnapshot(Map<String, String> inputs, List<GameHistorySnapshot> games) {
    this.inputs = inputs;
    this.games = games;
  }

  /**
   * Gets inputs.
   *
   * @return the inputs
   */
  public Map<String, String> getInputs() {
    return inputs;
  }

  /**
   * Gets games.
   *
   * @return the games
   */
  public List<GameHistorySnapshot> getGames() {
    return games;
  }

  /** The type Game history snapshot. */
  public static class GameHistorySnapshot {
    private final String gameName;
    private final String errorMessage;
    private final List<BannerSnapshot> banners;

    /**
     * Instantiates a new Game history snapshot.
     *
     * @param gameName the game name
     * @param errorMessage the error message
     * @param banners the banners
     */
    public GameHistorySnapshot(String gameName, String errorMessage, List<BannerSnapshot> banners) {
      this.gameName = gameName;
      this.errorMessage = errorMessage;
      this.banners = banners;
    }

    /**
     * Gets game name.
     *
     * @return the game name
     */
    public String getGameName() {
      return gameName;
    }

    /**
     * Gets error message.
     *
     * @return the error message
     */
    public String getErrorMessage() {
      return errorMessage;
    }

    /**
     * Gets banners.
     *
     * @return the banners
     */
    public List<BannerSnapshot> getBanners() {
      return banners;
    }
  }

  /** The type Banner snapshot. */
  public static class BannerSnapshot {
    private final String type;
    private final String totalPulls;
    private final String currentPity;
    private final List<PullSnapshot> pullNames;
    private final List<Integer> pities;

    /**
     * Instantiates a new Banner snapshot.
     *
     * @param type the type
     * @param totalPulls the total pulls
     * @param currentPity the current pity
     * @param pullNames the pull names
     * @param pities the pities
     */
    public BannerSnapshot(
        String type,
        String totalPulls,
        String currentPity,
        List<PullSnapshot> pullNames,
        List<Integer> pities) {
      this.type = type;
      this.totalPulls = totalPulls;
      this.currentPity = currentPity;
      this.pullNames = pullNames;
      this.pities = pities;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
      return type;
    }

    /**
     * Gets total pulls.
     *
     * @return the total pulls
     */
    public String getTotalPulls() {
      return totalPulls;
    }

    /**
     * Gets current pity.
     *
     * @return the current pity
     */
    public String getCurrentPity() {
      return currentPity;
    }

    /**
     * Gets pulls.
     *
     * @return the pulls
     */
    public List<PullSnapshot> getPulls() {
      return pullNames;
    }

    /**
     * Gets pities.
     *
     * @return the pities
     */
    public List<Integer> getPities() {
      return pities;
    }
  }

  /** The type Pull snapshot. */
  public static class PullSnapshot {
    private final String name;
    private final String type;
    private final int rarity;

    /**
     * Instantiates a new Pull snapshot.
     *
     * @param name the name
     * @param type the type
     * @param rarity the rarity
     */
    public PullSnapshot(String name, String type, int rarity) {
      this.name = name;
      this.type = type;
      this.rarity = rarity;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
      return name;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
      return type;
    }

    /**
     * Gets rarity.
     *
     * @return the rarity
     */
    public int getRarity() {
      return rarity;
    }
  }
}

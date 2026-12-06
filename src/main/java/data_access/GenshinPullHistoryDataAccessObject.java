package data_access;

import entity.*;
import okhttp3.HttpUrl;

/** The type Genshin pull history data access object. */
public class GenshinPullHistoryDataAccessObject extends HoyoverseGamePullHistoriesTemplate {
  private static final int CHARACTER_EVENT = 301;
  private static final int WEAPON = 302;
  private static final int STANDARD = 200;
  private static final int BEGINNER = 100;
  private static final int CHRONICLED = 500;

  /**
   * Instantiates a new Genshin pull history data access object.
   *
   * @param collectableFactory the collectable factory
   * @param gamePullHistoriesFactory the game pull histories factory
   * @param pullHistoryFactory the pull history factory
   */
  public GenshinPullHistoryDataAccessObject(
      CollectableFactory collectableFactory,
      GamePullHistoriesFactory gamePullHistoriesFactory,
      PullHistoryFactory pullHistoryFactory) {
    super(collectableFactory, gamePullHistoriesFactory, pullHistoryFactory);
  }

  @Override
  public GamePullHistories getGamePullHistory(String game, String wishHistoryURL) {
    HttpUrl originalURL = HttpUrl.parse(wishHistoryURL);

    if (originalURL == null || !originalURL.isHttps()) {
      throw new IllegalArgumentException("Invalid warp history URL :(");
    }

    String authkey = originalURL.queryParameter("authkey");
    String authkeyVer = originalURL.queryParameter("authkey_ver");
    String signType = originalURL.queryParameter("sign_type");

    if (authkey == null || authkeyVer == null || signType == null) {
      throw new IllegalArgumentException("Missing authorization parameters :(");
    }
    GamePullHistories histories = gamePullHistoriesFactory.create(game);

    histories.addHistory(
        getPullHistory(authkey, authkeyVer, signType, CHARACTER_EVENT, "Character"));

    histories.addHistory(getPullHistory(authkey, authkeyVer, signType, WEAPON, "Weapon"));

    histories.addHistory(getPullHistory(authkey, authkeyVer, signType, STANDARD, "Standard"));

    histories.addHistory(getPullHistory(
      authkey, authkeyVer, signType, BEGINNER, "Beginner"
    ));

    histories.addHistory(getPullHistory(authkey, authkeyVer, signType, CHRONICLED, "Chronicled"));

    return histories;
  }

  @Override
  protected String getAPIURL() {
    return "https://public-operation-hk4e-sg.hoyoverse.com" + "/gacha_info/api/getGachaLog";
  }

  @Override
  protected int getPageSize() {
    return 20;
  }

  @Override
  protected String getGameBiz() {
    return "hk4e_global";
  }

  @Override
  protected String getGameName() {
    return "Genshin Impact";
  }
}

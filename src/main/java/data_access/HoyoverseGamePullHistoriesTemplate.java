package data_access;

import entity.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import use_case.pull_history.PullHistoryDataAccessInterface;

/** The type Hoyoverse game pull histories template. */
public abstract class HoyoverseGamePullHistoriesTemplate implements PullHistoryDataAccessInterface {
  private final String apiUrl = getAPIURL();
  private final String gameBiz = getGameBiz();
  private final String gameName = getGameName();

  private final int pageSize = getPageSize();
  private final CollectableFactory collectableFactory;

  /** The Game pull histories factory. */
  protected final GamePullHistoriesFactory gamePullHistoriesFactory;

  private final PullHistoryFactory pullHistoryFactory;
  private final OkHttpClient client;

  /**
   * Instantiates a new Hoyoverse game pull histories template.
   *
   * @param collectableFactory the collectable factory
   * @param gamePullHistoriesFactory the game pull histories factory
   * @param pullHistoryFactory the pull history factory
   */
  protected HoyoverseGamePullHistoriesTemplate(
      CollectableFactory collectableFactory,
      GamePullHistoriesFactory gamePullHistoriesFactory,
      PullHistoryFactory pullHistoryFactory) {
    this.collectableFactory = collectableFactory;
    this.gamePullHistoriesFactory = gamePullHistoriesFactory;
    this.pullHistoryFactory = pullHistoryFactory;
    this.client =
        new OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build();
  }

  /**
   * Gets pull history.
   *
   * @param authkey the authkey
   * @param authkeyVer the authkey ver
   * @param signType the sign type
   * @param bannerId the banner id
   * @param bannerName the banner name
   * @return the pull history
   */
  protected PullHistory getPullHistory(
      String authkey, String authkeyVer, String signType, int bannerId, String bannerName) {
    List<Collectable> collectables = new ArrayList<>();

    String endId = "0";
    int currentPity = 0;
    boolean foundFiveStar = false;

    Set<String> visitedEndIds = new HashSet<>();

    while (true) {
      HttpUrl requestUrl = createRequestUrl(authkey, authkeyVer, signType, endId, bannerId);

      JSONArray records = fetchPage(requestUrl);

      if (records.length() == 0) {
        break;
      }

      // goes through each record in the page
      for (int i = 0; i < records.length(); i++) {

        JSONObject record = records.getJSONObject(i);

        String name = record.getString("name");
        String type = record.getString("item_type");

        int rarity = Integer.parseInt(record.getString("rank_type"));
        // special case for Star rail
        if ("Light Cone".equalsIgnoreCase(type)) {
          type = "Weapon";
        }
        Collectable collectable = collectableFactory.create(name, type, rarity);

        collectables.add(collectable);

        // if we haven't found a five star yet and the rarity is 5, set flag to true.
        if (rarity == 5 && !foundFiveStar) {
          foundFiveStar = true;
          // if we haven't found a five star yet, increase pity.
        } else if (!foundFiveStar) {
          currentPity++;
        }
      }

      String nextEndId = records.getJSONObject(records.length() - 1).getString("id");

      // add the next endId
      if (!visitedEndIds.add(nextEndId)) {
        break;
      }
      endId = nextEndId;
    }
    return pullHistoryFactory.create(bannerName, collectables.size(), currentPity, collectables);
  }

  /**
   * Creates the Request URL.
   *
   * @param authkey The authentication key.
   * @param authkeyVer The version of the auth key.
   * @param signType the sign type
   * @param endId the end item id
   * @param bannerId the banner id
   * @return the HttpUrl
   */
  private HttpUrl createRequestUrl(
      String authkey, String authkeyVer, String signType, String endId, int bannerId) {
    return HttpUrl.parse(apiUrl)
        .newBuilder()
        .addQueryParameter("authkey", authkey)
        .addQueryParameter("authkey_ver", authkeyVer)
        .addQueryParameter("sign_type", signType)
        .addQueryParameter("lang", "en")
        .addQueryParameter("game_biz", gameBiz)
        .addQueryParameter("size", String.valueOf(pageSize))
        .addQueryParameter("gacha_type", String.valueOf(bannerId))
        .addQueryParameter("end_id", endId)
        .build(); // builds the url for calling the API
  }

  /**
   * Fetches one page of data.
   *
   * @param url the built HttpUrl
   * @return A JSON array of data.
   */
  private JSONArray fetchPage(HttpUrl url) {
    Request request =
        new Request.Builder().url(url).get().addHeader("Accept", "application/json").build();

    try (Response response = client.newCall(request).execute()) {

      if (!response.isSuccessful() || response.body() == null) {
        throw new IOException("HTTP error: " + response.code());
      }

      JSONObject json = new JSONObject(response.body().string());
      // return code, tells you whether the request succeeded or if it failed.
      // most apis use their own custom return codes :D
      int retCode = json.optInt("retcode", -999);

      // for hoyoverse, if the return code is 0 it's a success!
      if (retCode != 0) {
        throw new IOException("HoYoverse API error: " + retCode);
      }
      // gets the data associated with the page pull history
      JSONObject data = json.optJSONObject("data");

      if (data == null) {
        return new JSONArray();
      }

      JSONArray records = data.optJSONArray("list");

      return records == null ? new JSONArray() : records;
    } catch (IOException e) {
      String exceptionString = "Failed to retrieve %s pull records";
      throw new IllegalStateException(String.format(exceptionString, gameName));
    }
  }

  /**
   * Gets the API url.
   *
   * @return the apiurl
   */
  protected abstract String getAPIURL();

  /**
   * Gets page size.
   *
   * @return the page size
   */
  protected abstract int getPageSize();

  /**
   * Gets game biz.
   *
   * @return the game biz
   */
  protected abstract String getGameBiz();

  /**
   * Gets game name.
   *
   * @return the game name
   */
  protected abstract String getGameName();
}

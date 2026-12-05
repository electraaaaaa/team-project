package data_access;

import entity.*;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import use_case.pull_history.PullHistoryDataAccessInterface;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public abstract class HoyoverseGamePullHistoriesTemplate implements PullHistoryDataAccessInterface {
  private final String API_URL = getAPIURL();
  private final String GAME_BIZ = getGameBiz();
  private final String GAME_NAME = getGameName();

  private final int PAGE_SIZE = getPageSize();
  private final CollectableFactory collectableFactory;
  protected final GamePullHistoriesFactory gamePullHistoriesFactory;
  private final PullHistoryFactory pullHistoryFactory;
  private final OkHttpClient client;

  protected HoyoverseGamePullHistoriesTemplate(CollectableFactory collectableFactory, GamePullHistoriesFactory gamePullHistoriesFactory, PullHistoryFactory pullHistoryFactory) {
    this.collectableFactory = collectableFactory;
    this.gamePullHistoriesFactory = gamePullHistoriesFactory;
    this.pullHistoryFactory = pullHistoryFactory;
    this.client = new OkHttpClient.Builder()
      .connectTimeout(15, TimeUnit.SECONDS)
      .readTimeout(15, TimeUnit.SECONDS)
      .build();
  }

  protected PullHistory getPullHistory(String authkey, String authkeyVer, String signType, int bannerId, String bannerName) {
    List<Collectable> collectables = new ArrayList<>();

    String endId = "0";
    int currentPity = 0;
    boolean foundFiveStar = false;

    Set<String> visitedEndIds = new HashSet<>();

    while(true) {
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
        if ("Light Cone".equalsIgnoreCase(type)) { type = "Weapon"; }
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

      String nextEndId = records
        .getJSONObject(records.length() - 1)
        .getString("id");

      // add the next endId
      if (!visitedEndIds.add(nextEndId)) {
        break;
      }
      endId = nextEndId;
    }
    return pullHistoryFactory.create(
      bannerName,
      collectables.size(),
      currentPity,
      collectables
    );
  }

  private HttpUrl createRequestUrl(String authkey, String authkeyVer, String signType, String endId, int bannerId) {
    return HttpUrl.parse(API_URL)
      .newBuilder()
      .addQueryParameter("authkey", authkey)
      .addQueryParameter("authkey_ver", authkeyVer)
      .addQueryParameter("sign_type", signType)
      .addQueryParameter("lang","en")
      .addQueryParameter("game_biz", GAME_BIZ)
      .addQueryParameter("size", String.valueOf(PAGE_SIZE))
      .addQueryParameter("gacha_type", String.valueOf(bannerId))
      .addQueryParameter("end_id", endId)
      .build(); // builds the url for calling the API
  }

  private JSONArray fetchPage(HttpUrl url) {
    Request request = new Request.Builder()
      .url(url)
      .get()
      .addHeader("Accept", "application/json")
      .build();

    try (Response response = client.newCall(request).execute()) {

      if (!response.isSuccessful() || response.body() == null) {
        throw new IOException(
          "HTTP error: " + response.code()
        );
      }

      JSONObject json = new JSONObject(response.body().string());
      // return code, tells you whether the request succeeded or if it failed.
      // most apis use their own custom return codes :D
      int retCode = json.optInt("retcode", -999);

      // for hoyoverse, if the return code is 0 it's a success!
      if (retCode != 0) {
        throw new IOException(
          "HoYoverse API error: " + retCode
        );
      }
      // gets the data associated with the page pull history
      JSONObject data = json.optJSONObject("data");

      if (data == null) {
        return new JSONArray();
      }

      JSONArray records = data.optJSONArray("list");

      return records == null
        ? new JSONArray()
        : records; }

    catch (IOException e) {
      String exceptionString = "Failed to retrieve %s pull records";
      throw new IllegalStateException(
        String.format(exceptionString, GAME_NAME)
      );


    }
  }
  protected abstract String getAPIURL();

  protected abstract int getPageSize();

  protected abstract String getGameBiz();

  protected abstract String getGameName();

}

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

public class GenshinPullHistoryDataAccessObject implements PullHistoryDataAccessInterface {
  private static final String API_URL = "https://public-operation-hk4e-sg.hoyoverse.com"
    + "/gacha_info/api/getGachaLog";

  private static final int PAGE_SIZE = 20;
  private static final int CHARACTER_EVENT = 301;
  private static final int WEAPON = 302;
  private static final int STANDARD = 200;
  private static final int BEGINNER = 100;
  private static final int CHRONICLED = 500;
  private final OkHttpClient client;

  private final CollectableFactory collectableFactory;
  private final GamePullHistoriesFactory gamePullHistoriesFactory;
  private final PullHistoryFactory pullHistoryFactory;


  public GenshinPullHistoryDataAccessObject(CollectableFactory collectableFactory,
                                            GamePullHistoriesFactory gamePullHistoriesFactory,
                                            PullHistoryFactory pullHistoryFactory) {
    this.collectableFactory = collectableFactory;
    this.gamePullHistoriesFactory = gamePullHistoriesFactory;
    this.pullHistoryFactory = pullHistoryFactory;
    this.client = new OkHttpClient.Builder()
      .connectTimeout(15, TimeUnit.SECONDS)
      .readTimeout(15, TimeUnit.SECONDS)
      .build();
  }

  @Override
  public GamePullHistories getGamePullHistory(Game game, String wishHistoryURL) {
    HttpUrl originalURL = HttpUrl.parse(wishHistoryURL);

    if (originalURL == null || !originalURL.isHttps()) {
      throw new IllegalArgumentException(
        "Invalid warp history URL :("
      );
    }

    String authkey = originalURL.queryParameter("authkey");
    String authkeyVer = originalURL.queryParameter("authkey_ver");
    String signType = originalURL.queryParameter("sign_type");

    if (authkey == null || authkeyVer == null || signType == null) {
      throw new IllegalArgumentException(
        "Missing authorization parameters :("
      );
    }
    GamePullHistories histories = gamePullHistoriesFactory.create(game);

    histories.addHistory(getPullHistory(
      authkey, authkeyVer, signType, CHARACTER_EVENT, "Character"
    ));

    histories.addHistory(getPullHistory(
      authkey, authkeyVer, signType, WEAPON, "Weapon"
    ));

    histories.addHistory(getPullHistory(
      authkey, authkeyVer, signType, STANDARD, "Standard"
    ));

    histories.addHistory(getPullHistory(
      authkey, authkeyVer, signType, BEGINNER, "Character"
    ));

    histories.addHistory(getPullHistory(
      authkey, authkeyVer, signType, CHRONICLED, "Character"
    ));

    return histories;
  }

  private PullHistory getPullHistory(String authkey, String authkeyVer, String signType, int bannerId, String bannerName) {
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
        .getJSONObject(records.length())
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
      .addQueryParameter("game_biz", "hk4e_global")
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
        throw new IllegalStateException(
          "Failed to retrieve Genshin wish records"
        );


    }
  }
}



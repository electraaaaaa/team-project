package data_access;

import entity.GameFactory;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/** The abstract Game Data DAO which has a general template of how the game data is pulled. */
public abstract class AbstractGameDataAccessObject {

  /** The Game factory. */
  protected final GameFactory gameFactory;

  /** The Http client. */
  protected final OkHttpClient httpClient;

  private final String configPath;

  /**
   * Constructs the Abstract Game Data Access Object.
   *
   * @param gameFactory : The game factory to create Games.
   * @param configPath : The path to the config file.
   */
  public AbstractGameDataAccessObject(GameFactory gameFactory, String configPath) {

    this.gameFactory = gameFactory;
    this.configPath = configPath;

    this.httpClient =
        new OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build();
  }

  /**
   * Fetches the JSON from the URL.
   *
   * @param url : The URL to build the request from.
   * @return JSONArray
   */
  protected JSONArray fetchJson(String url) {
    Request request = new Request.Builder().url(url).get().build();

    try (Response response = httpClient.newCall(request).execute()) {
      if (!response.isSuccessful()) {
        throw new IllegalStateException("API request failed with status: " + response.code());
      }

      if (response.body() == null) {
        throw new IllegalStateException("API returned an empty response.");
      }

      return new JSONArray(response.body().string());

    } catch (IOException exception) {
      throw new IllegalStateException("Failed to retrieve game data.", exception);
    }
  }

  /**
   * Fetches the config file data contents.
   *
   * @return JSONObject
   */
  protected JSONObject fetchConfig() {
    try (InputStream inputStream = getClass().getResourceAsStream(configPath)) {

      if (inputStream == null) {
        throw new IllegalStateException("Could not find game configuration: " + configPath);
      }

      String json = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

      return new JSONObject(json);

    } catch (IOException exception) {
      throw new IllegalStateException("Failed to load game configuration.", exception);
    }
  }

  /**
   * Parses the Money Packages from the config data.
   *
   * @param config : The config data JSON data.
   * @return A map from the amount of game currency to the real life money price in CAD.
   */
  protected Map<Float, Float> parseMoneyPackages(JSONObject config) {
    JSONObject packagesJson = config.getJSONObject("moneyPackages");

    Map<Float, Float> moneyPackages = new LinkedHashMap<>();

    for (String currencyAmount : packagesJson.keySet()) {
      float amount = Float.parseFloat(currencyAmount);
      float price = packagesJson.getFloat(currencyAmount);

      moneyPackages.put(amount, price);
    }

    return moneyPackages;
  }

  /**
   * Loads the JSON files from a folder path and index path.
   *
   * @param folderPath : The folder path.
   * @param indexPath : The index path.
   * @return A list of JSON objects.
   */
  protected List<JSONObject> loadJsonFiles(String folderPath, String indexPath) {
    try (InputStream indexStream = getClass().getResourceAsStream(indexPath)) {

      if (indexStream == null) {
        throw new IllegalStateException("Could not find index: " + indexPath);
      }

      String indexJson = new String(indexStream.readAllBytes(), StandardCharsets.UTF_8);

      JSONArray fileNames = new JSONArray(indexJson);
      List<JSONObject> results = new ArrayList<>();

      for (int i = 0; i < fileNames.length(); i++) {
        String fileName = fileNames.getString(i);
        String filePath = folderPath + fileName;

        try (InputStream fileStream = getClass().getResourceAsStream(filePath)) {
          if (fileStream == null) {
            throw new IllegalStateException("Could not find file: " + filePath);
          }

          String json = new String(fileStream.readAllBytes(), StandardCharsets.UTF_8);

          results.add(new JSONObject(json));
        }
      }

      return results;

    } catch (IOException exception) {
      throw new IllegalStateException("Failed to load JSON resources.", exception);
    }
  }
}

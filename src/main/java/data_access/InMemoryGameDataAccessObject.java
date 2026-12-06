package data_access;

import entity.Game;
import entity.PitySystem;
import entity.PitySystemFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import use_case.calculate_probability.ProbabilityPityDataAccessInterface;
import use_case.cost_conversion.ConversionGameDataAccessInterface;

/** The type In memory game data access object. */
public class InMemoryGameDataAccessObject
    implements ProbabilityPityDataAccessInterface, ConversionGameDataAccessInterface {
  /** The constant GENSHIN. */
  public static final String GENSHIN = "Genshin Impact";

  /** The constant STAR_RAIL. */
  public static final String STAR_RAIL = "Honkai: Star Rail";

  /** The constant CHARACTER. */
  public static final String CHARACTER = "Character";

  /** The constant WEAPON. */
  public static final String WEAPON = "Weapon";

  /** The constant STANDARD. */
  public static final String STANDARD = "Standard";

  private final Map<String, Map<String, PitySystem>> pitySystems = new LinkedHashMap<>();
  private final Map<String, Game> games = new LinkedHashMap<>();

  /** Instantiates a new In memory game data access object. */
  public InMemoryGameDataAccessObject() {
    final PitySystemFactory pitySystemFactory = new PitySystemFactory();

    final Map<String, PitySystem> genshin = new LinkedHashMap<>();
    genshin.put(CHARACTER, pitySystemFactory.create(0.006f, 74, 0.06f, 90));
    genshin.put(WEAPON, pitySystemFactory.create(0.007f, 63, 0.07f, 80));
    genshin.put(STANDARD, pitySystemFactory.create(0.006f, 74, 0.06f, 90));
    pitySystems.put(GENSHIN, genshin);

    final Map<String, PitySystem> starRail = new LinkedHashMap<>();
    starRail.put(CHARACTER, pitySystemFactory.create(0.006f, 74, 0.06f, 90));
    // couldn't find the soft pity increase for light cones, using genshin's rule (base rate x 10 =
    // 8%)
    starRail.put(WEAPON, pitySystemFactory.create(0.008f, 66, 0.08f, 80));
    starRail.put(STANDARD, pitySystemFactory.create(0.006f, 74, 0.06f, 90));
    pitySystems.put(STAR_RAIL, starRail);
  }

  /**
   * Add game.
   *
   * @param game the game
   */
  public void addGame(Game game) {
    games.put(game.getName(), game);
  }

  @Override
  public Game getGame(String gameName) {
    return games.get(gameName);
  }

  /**
   * Gets all games.
   *
   * @return the all games
   */
  public List<Game> getAllGames() {
    return new ArrayList<>(games.values());
  }

  @Override
  public PitySystem getPitySystem(String gameName, String bannerType) {
    final Map<String, PitySystem> gamePitySystems = pitySystems.get(gameName);
    if (gamePitySystems == null) {
      return null;
    }
    return gamePitySystems.get(bannerType);
  }

  /**
   * Gets game names.
   *
   * @return the game names
   */
  public List<String> getGameNames() {

    return new ArrayList<>(pitySystems.keySet());
  }

  /**
   * Gets banner types.
   *
   * @return the banner types
   */
  public List<String> getBannerTypes() {

    return List.of(CHARACTER, WEAPON, STANDARD);
  }
}

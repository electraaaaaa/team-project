package entity;

import java.util.List;
import java.util.Map;

/** The type Game. */
public class Game {
  private final String name;
  private final String gameCurrency;
  private final Map<Float, Float> moneyPackages;
  private final List<Collectable> collectables;
  private final List<Banner> banners;

  /**
   * Creates a new user with the given non-empty name and non-empty password.
   *
   * @param name the Game name
   * @param gameCurrency the name of the game Currency
   * @param moneyPackages a mapping of game currency to the real life currency cost from packages in
   *     the game
   * @param collectables a list of collectables in the game
   * @param banners the banners
   * @throws IllegalArgumentException if the name is empty
   */
  public Game(
      String name,
      String gameCurrency,
      Map<Float, Float> moneyPackages,
      List<Collectable> collectables,
      List<Banner> banners) {
    if ("".equals(name)) {
      throw new IllegalArgumentException("Name cannot be empty");
    }
    this.name = name;
    this.gameCurrency = gameCurrency;
    this.moneyPackages = moneyPackages;
    this.collectables = collectables;
    this.banners = banners;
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
   * Gets game currency.
   *
   * @return the game currency
   */
  public String getGameCurrency() {
    return gameCurrency;
  }

  /**
   * Gets pity rule.
   *
   * @param banner the banner
   * @return the pity rule
   */
  public PitySystem getPityRule(Banner banner) {
    return new PitySystem(0, 0, 0, 0);
  }

  /**
   * Gets cost of pulls.
   *
   * @param pulls the pulls
   * @return the cost of pulls
   */
  public int getCostOfPulls(int pulls) {
    return pulls * 160;
  }

  /**
   * Gets money packages.
   *
   * @return the money packages
   */
  public Map<Float, Float> getMoneyPackages() {
    return moneyPackages;
  }

  /**
   * Gets price currency.
   *
   * @return the price currency
   */
  public String getPriceCurrency() {
    return "CAD";
  }

  /**
   * Gets all banners.
   *
   * @return the all banners
   */
  public List<Banner> getAllBanners() {
    return banners;
  }

  /**
   * Gets all collectables.
   *
   * @return the all collectables
   */
  public List<Collectable> getAllCollectables() {
    return collectables;
  }
}

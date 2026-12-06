package entity;

import java.util.List;
import java.util.Map;

/** Factory for creating Game objects. */
public class GameFactory {

  /**
   * Create game.
   *
   * @param name the name
   * @param gameCurrency the game currency
   * @param moneyPackages the money packages
   * @param collectables the collectables
   * @param banners the banners
   * @return the game
   */
  public Game create(
      String name,
      String gameCurrency,
      Map<Float, Float> moneyPackages,
      List<Collectable> collectables,
      List<Banner> banners) {
    return new Game(name, gameCurrency, moneyPackages, collectables, banners);
  }
}

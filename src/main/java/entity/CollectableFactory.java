package entity;

/** The type Collectable factory. */
public class CollectableFactory {
  /**
   * Factory for creating Collectable objects. @param name the name
   *
   * @param type the type
   * @param rarity the rarity
   * @return the collectable
   */
  public Collectable create(String name, String type, int rarity) {
    return new Collectable(name, type, rarity);
  }
}

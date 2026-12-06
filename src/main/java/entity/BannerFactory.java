package entity;

import java.time.Instant;
import java.util.List;
import java.util.Map;

/** Factory for creating Banner objects. */
public class BannerFactory {

  /**
   * Create banner.
   *
   * @param id the id
   * @param name the name
   * @param startDate the start date
   * @param endDate the end date
   * @param rates the rates
   * @param pity the pity
   * @param type the type
   * @param featuredItems the featured items
   * @return the banner
   */
  public Banner create(
      int id,
      String name,
      Instant startDate,
      Instant endDate,
      Map<String, Float> rates,
      int pity,
      String type,
      List<Collectable> featuredItems) {
    return new Banner(id, name, startDate, endDate, rates, pity, type, featuredItems);
  }
}

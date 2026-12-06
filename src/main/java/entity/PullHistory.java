package entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** The type Pull history. */
public class PullHistory {
  private final String type;
  private final int totalPulls;
  private final int currentPity;
  private final List<Collectable> pullList;

  /**
   * Creates a new pull history object.
   *
   * @param type the game String assigned to a given game
   * @param totalPulls the total amount of pulls in the pullList (equivalent to pullList.length())
   * @param currentPity The current pity number
   * @param pullList a list of pull objects in a collection/List
   * @throws IllegalArgumentException if the name is empty
   */
  public PullHistory(String type, int totalPulls, int currentPity, List<Collectable> pullList) {
    this.type = type;
    this.totalPulls = totalPulls;
    this.currentPity = currentPity;
    this.pullList = pullList;
  }

  /**
   * Add pull.
   *
   * @param pull the pull
   */
  public void addPull(Collectable pull) {
    this.pullList.add(pull);
  }

  /**
   * Count by rarity int.
   *
   * @param rarity the rarity
   * @return the int
   */
  public int countByRarity(int rarity) {
    int count = 0;
    for (int i = 0; i < pullList.size(); i++) {
      if (pullList.get(i).getRarity() == rarity) {
        count += 1;
      }
    }
    return count;
  }

  /**
   * Gets pity per pull.
   *
   * @return the pity per pull
   */
  public List<Integer> getPityPerPull() {
    Integer[] result = new Integer[pullList.size()];
    int pity = 0;

    // walk from the oldest pull (last index) to the newest (index 0)
    for (int i = pullList.size() - 1; i >= 0; i--) {
      pity++;
      result[i] = pity;
      if (pullList.get(i).getRarity() == 5) {
        pity = 0; // a 5-star resets the counter
      }
    }
    return new ArrayList<>(Arrays.asList(result));
  }

  /**
   * Gets total pulls.
   *
   * @return the total pulls
   */
  public int getTotalPulls() {
    return totalPulls;
  }

  /**
   * Gets current pity.
   *
   * @return the current pity
   */
  public int getCurrentPity() {
    return currentPity;
  }

  /**
   * Gets type.
   *
   * @return the type
   */
  public String getType() {
    return type;
  }

  /**
   * Gets pull list.
   *
   * @return the pull list
   */
  public List<Collectable> getPullList() {
    return pullList;
  }
}

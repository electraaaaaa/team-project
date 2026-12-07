package interface_adapter.pull_history;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** State for the pull history of one banner type. */
public class PHState {

  private String type = "";
  private String totalPulls = "";
  private String currentPity = "";

  private List<Map<String, Object>> pulls = new ArrayList<>();
  private List<Integer> pities = new ArrayList<>();

  /**
   * Gets pities.
   *
   * @return the pities
   */
  public List<Integer> getPities() {
    return pities;
  }

  /**
   * Sets pities.
   *
   * @param pities the pities
   */
  public void setPities(List<Integer> pities) {
    this.pities = pities;
  }

  /**
   * Gets pulls.
   *
   * @return the pulls
   */
  public List<Map<String, Object>> getPulls() {
    return pulls;
  }

  /**
   * Sets pulls.
   *
   * @param pulls the pulls
   */
  public void setPulls(List<Map<String, Object>> pulls) {
    this.pulls = pulls;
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
   * Sets type.
   *
   * @param type the type
   */
  public void setType(String type) {
    this.type = type;
  }

  /**
   * Gets total pulls.
   *
   * @return the total pulls
   */
  public String getTotalPulls() {
    return totalPulls;
  }

  /**
   * Sets total pulls.
   *
   * @param totalPulls the total pulls
   */
  public void setTotalPulls(String totalPulls) {
    this.totalPulls = totalPulls;
  }

  /**
   * Gets current pity.
   *
   * @return the current pity
   */
  public String getCurrentPity() {
    return currentPity;
  }

  /**
   * Sets current pity.
   *
   * @param currentPity the current pity
   */
  public void setCurrentPity(String currentPity) {
    this.currentPity = currentPity;
  }
}

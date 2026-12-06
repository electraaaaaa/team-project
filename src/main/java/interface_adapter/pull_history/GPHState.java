package interface_adapter.pull_history;

import java.util.ArrayList;
import java.util.List;

/** State for the game pull histories of one game. */
public class GPHState {

  private String gameName = "";
  private List<PHState> pullHistories = new ArrayList<>();
  private String errorMessage = "";

  /**
   * Gets game name.
   *
   * @return the game name
   */
  public String getGameName() {
    return gameName;
  }

  /**
   * Sets game name.
   *
   * @param gameName the game name
   */
  public void setGameName(String gameName) {
    this.gameName = gameName;
  }

  /**
   * Gets pull histories.
   *
   * @return the pull histories
   */
  public List<PHState> getPullHistories() {
    return pullHistories;
  }

  /**
   * Sets pull histories.
   *
   * @param pullHistories the pull histories
   */
  public void setPullHistories(List<PHState> pullHistories) {
    this.pullHistories = new ArrayList<>(pullHistories);
  }

  /**
   * Gets error message.
   *
   * @return the error message
   */
  public String getErrorMessage() {
    return errorMessage;
  }

  /**
   * Sets error message.
   *
   * @param errorMessage the error message
   */
  public void setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
  }
}

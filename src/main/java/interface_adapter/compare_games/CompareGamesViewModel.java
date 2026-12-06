package interface_adapter.compare_games;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/** View model for the Compare Across Games use case. */
public class CompareGamesViewModel {

  private String game1;
  private String game2;
  private String probability1;
  private String probability2;

  private final PropertyChangeSupport support = new PropertyChangeSupport(this);

  /**
   * Sets results.
   *
   * @param game1 the game 1
   * @param game2 the game 2
   * @param probability1 the probability 1
   * @param probability2 the probability 2
   */
  public void setResults(String game1, String game2, String probability1, String probability2) {
    this.game1 = game1;
    this.game2 = game2;
    this.probability1 = probability1;
    this.probability2 = probability2;

    support.firePropertyChange("results", null, this);
  }

  /**
   * Gets game 1.
   *
   * @return the game 1
   */
  public String getGame1() {
    return game1;
  }

  /**
   * Gets game 2.
   *
   * @return the game 2
   */
  public String getGame2() {
    return game2;
  }

  /**
   * Gets probability 1.
   *
   * @return the probability 1
   */
  public String getProbability1() {
    return probability1;
  }

  /**
   * Gets probability 2.
   *
   * @return the probability 2
   */
  public String getProbability2() {
    return probability2;
  }

  /**
   * Add property change listener.
   *
   * @param listener the listener
   */
  public void addPropertyChangeListener(PropertyChangeListener listener) {
    support.addPropertyChangeListener(listener);
  }
}

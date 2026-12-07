package interface_adapter.compare_games;

import java.util.ArrayList;
import java.util.List;

/** View model for the Compare Across Games use case. */
public class CompareGamesViewModel {

  private String game1;
  private String game2;
  private String probability1;
  private String probability2;

  // Store listeners that need to be notified of changes.
  private final List<CompareGamesViewModelListener> listeners = new ArrayList<>();

  /**
   * Sets the comparison results and notifies listeners.
   *
   * @param game1 the first game
   * @param game2 the second game
   * @param probability1 the probability for game 1
   * @param probability2 the probability for game 2
   */
  public void setResults(String game1, String game2, String probability1, String probability2) {
    this.game1 = game1;
    this.game2 = game2;
    this.probability1 = probability1;
    this.probability2 = probability2;

    notifyListeners();
    ;
  }

  public String getGame1() {
    return game1;
  }

  public String getGame2() {
    return game2;
  }

  /**
   * Gets the probability for game 1.
   *
   * @return the probability for game 1
   */
  public String getProbability1() {
    return probability1;
  }

  /**
   * Gets the probability for game 2.
   *
   * @return the probability for game 2
   */
  public String getProbability2() {
    return probability2;
  }

  /** Register a listener. */
  public void addListener(CompareGamesViewModelListener listener) {
    listeners.add(listener);
  }

  /** Notify listeners when results change. */
  private void notifyListeners() {
    for (CompareGamesViewModelListener listener : listeners) {
      listener.onResultsChanged();
    }
  }
}

package interface_adapter.compare_games;

import use_case.compare_games.CompareGamesInputBoundary;
import use_case.compare_games.CompareGamesInputData;

/** Controller for the Compare Across Games use case. */
public class CompareGamesController {

  private final CompareGamesInputBoundary interactor;

  /**
   * Instantiates a new Compare games controller.
   *
   * @param interactor the interactor
   */
  public CompareGamesController(CompareGamesInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Passes the player's selections to the use case.
   *
   * @param game1 the game 1
   * @param game2 the game 2
   * @param banner1 the banner 1
   * @param banner2 the banner 2
   * @param numberOfPulls the number of pulls
   * @param pity1 the pity 1
   * @param pity2 the pity 2
   */
  public void execute(
      String game1,
      String game2,
      String banner1,
      String banner2,
      int numberOfPulls,
      int pity1,
      int pity2) {

    CompareGamesInputData inputData =
        new CompareGamesInputData(game1, game2, banner1, banner2, numberOfPulls, pity1, pity2);

    interactor.execute(inputData);
  }
}

package data_access;

import entity.Game;
import java.util.ArrayList;
import java.util.List;
import use_case.game_data.GameDataAccessInterface;

/** The type Game data data access object. */
public class GameDataDataAccessObject implements GameDataAccessInterface {

  private final StarRailGameDataAccessObject starRailDAO;
  private final GenshinGameDataAccessObject genshinDAO;

  /**
   * Instantiates a new Game data data access object.
   *
   * @param starRailDAO the star rail dao
   * @param genshinDAO the genshin dao
   */
  public GameDataDataAccessObject(
      StarRailGameDataAccessObject starRailDAO, GenshinGameDataAccessObject genshinDAO) {
    this.starRailDAO = starRailDAO;
    this.genshinDAO = genshinDAO;
  }

  @Override
  public List<Game> getAllGames() {
    List<Game> games = new ArrayList<>();

    games.add(starRailDAO.getGame());
    games.add(genshinDAO.getGame());

    return games;
  }

  /**
   * Gets game names.
   *
   * @return the game names
   */
  public List<String> getGameNames() {
    List<String> gamesNames = new ArrayList<>();
    gamesNames.add(starRailDAO.getGame().getName());
    gamesNames.add(genshinDAO.getGame().getName());
    return gamesNames;
  }
}

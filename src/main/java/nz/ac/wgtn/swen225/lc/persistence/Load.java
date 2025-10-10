package nz.ac.wgtn.swen225.lc.persistence;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Colour;
import nz.ac.wgtn.swen225.lc.domain.Enemy;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Key;
import nz.ac.wgtn.swen225.lc.domain.Maze;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitLockTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.InfoFieldTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.LockedDoorTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

/**
 * Load is responsible for loading all relevant game information given a level
 * in .json format.
 *
 * @author Matthew Huang 300660875
 */
public class Load {
  /**
   * Prompts user to select a file, then calls load method given the string of the
   * selected file.
   *
   * @return Returns a DataStorage object.
   */
  public static DataStorage loadSave() {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Specify location to load file:");
    int userSelection = fileChooser.showSaveDialog(null);

    if (userSelection == JFileChooser.APPROVE_OPTION) {
      String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();
      return load(filePath);
    }

    throw new IllegalArgumentException("Exception: file not selected!");
  }

  /**
   * Returns a DataStorage class containing all relevant game information.
   *
   * @param file File path in a string format.
   * @return Returns a DataStorage object.
   */
  public static DataStorage load(String file) {
    try {
      FileReader reader = new FileReader(file);
      JsonObject jsonObject = new Gson().fromJson(reader, JsonObject.class);
      reader.close();

      JsonObject gameObject = jsonObject.getAsJsonObject("game");
      int currentLevel = jsonObject.get("level").getAsInt();
      JsonObject mazeObject = gameObject.getAsJsonObject("maze");

      JsonArray mazeGrid = mazeObject.getAsJsonArray("grid");
      Tile[][] grid = parseGrid(mazeGrid);
      int initialChipCount = mazeObject.get("initialNumberOfChips").getAsInt();

      JsonObject chapObject = gameObject.getAsJsonObject("chap");
      JsonObject chapInventory = chapObject.getAsJsonObject("inventory");
      JsonArray enemyObject = gameObject.getAsJsonArray("enemies");

      ArrayList<Actor> enemies = parseEnemies(enemyObject);

      int chapX = chapObject.get("x").getAsInt();
      int chapY = chapObject.get("y").getAsInt();

      Inventory inv = new Gson().fromJson(chapInventory, Inventory.class);
      Maze maze = new Maze(grid, initialChipCount);
      Chap chap = new Chap(chapX, chapY, maze, inv);
      Game game = new Game(maze, chap, enemies);

      DataStorage ds = new DataStorage();
      ds.setGame(game, currentLevel);

      return ds;

    } catch (IOException e) {
      System.out.println("Load Exception: " + e);

    }
    return null;
  }

  /**
   * Parses a tile array in the JSON file then returns it.
   *
   * @param mazeGrid JsonArray existing within the maze object.
   * @return Returns a Tile[][].
   */
  public static Tile[][] parseGrid(JsonArray mazeGrid) {
    int rows = mazeGrid.size();
    int cols = mazeGrid.get(0).getAsJsonArray().size();
    Tile[][] grid = new Tile[rows][cols];

    for (int row = 0; row < rows; row++) {
      JsonArray rowGrid = mazeGrid.get(row).getAsJsonArray();
      for (int col = 0; col < cols; col++) {
        String tileName = rowGrid.get(col).getAsString();
        grid[row][col] = getTileType(tileName);
      }
    }

    return grid;
  }

  /**
   * Parses an array list of enemies in the JSON file then returns it.
   *
   * @param enemyArray JsonArray existing within the game object.
   * @return Returns an array list of actors.
   */
  public static ArrayList<Actor> parseEnemies(JsonArray enemyArray) {
    int rows = enemyArray.size();
    ArrayList<Actor> enemies = new ArrayList<>();
    for (int row = 0; row < rows; row++) {
      JsonObject enemyObject = enemyArray.get(row).getAsJsonObject();
      Enemy enemy = new Gson().fromJson(enemyObject, Enemy.class);
      enemies.add(enemy);
    }

    return enemies;
  }

  /**
   * Returns a tile depending on the tile name string in the JSON file.
   *
   * @param tileName String of the tile name.
   * @return Returns a tile.
   */
  public static Tile getTileType(String tileName) {
    if (tileName.contains("InfoTile")) {
      String info = tileName.substring(tileName.indexOf("[") + 1, tileName.indexOf("]"));
      return new InfoFieldTile(info);
    }
    if (tileName.contains("KeyTile")) {
      String keyColour = tileName.substring(tileName.lastIndexOf("[") + 1, tileName.indexOf("]"));
      Key key = new Key(Colour.valueOf(keyColour));
      return new KeyTile(key);
    }
    if (tileName.contains("LockedDoorTile")) {
      String doorColour = tileName.substring(tileName.indexOf("[") + 1, tileName.indexOf("]"));
      return new LockedDoorTile(Colour.valueOf(doorColour));
    }

    switch (tileName) {
      case "ExitLockTile":
        return new ExitLockTile();

      case "ExitTile":
        return new ExitTile();

      case "FreeTile":
        return new FreeTile();

      case "TreasureTile":
        return new TreasureTile();

      case "WallTile":
        return new WallTile();

      default:
        throw new IllegalArgumentException("Exception: Tile not detected! ");
    }
  }
}

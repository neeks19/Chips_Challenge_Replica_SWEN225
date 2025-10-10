package nz.ac.wgtn.swen225.lc.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

/**
 * Save is responsible for saving the current game state into a .json file.
 *
 * @author Matthew Huang 300660875
 */
public class Save {
  private static int currentLevel;

  /**
   * Prompts user to select a location for the save file, then calls save method
   * saving the game to the given file path location.
   *
   * @param game Game that is currently being played.
   */
  public static void selectSave(Game game) {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Specify location to save file:");
    int userSelection = fileChooser.showSaveDialog(null);

    if (userSelection == JFileChooser.APPROVE_OPTION) {
      String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();

      if (!filePath.toLowerCase().endsWith(".json")) {
        filePath += ".json";
      }

      save(game, filePath);

    } else {
      System.out.println("Game not saved. ");
    }
  }

  /**
   * Saves the current game state to the given file path location.
   *
   * @param game Game that is currently being played.
   * @param file File path in a string location.
   */
  public static void save(Game game, String file) {
    try {
      Gson gson = new GsonBuilder()
          .setPrettyPrinting().registerTypeAdapter(Tile.class, new TileTypeAdapter()).create();

      FileWriter writer = new FileWriter(file);
      DataStorage ds = new DataStorage();

      ds.setGame(game, currentLevel);
      gson.toJson(ds, writer);
      writer.close();

      System.out.println(file);

    } catch (IOException e) {
      System.out.println("Save Exception: " + e);
    }
  }

  /**
   * Sets the current level such that it can be saved.
   *
   * @param level The int of the current level
   */
  public static void setLevel(int level) {
    currentLevel = level;
  }
}

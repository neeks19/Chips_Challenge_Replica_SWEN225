package nz.ac.wgtn.swen225.lc.persistence;

import java.io.*;

import javax.swing.JFileChooser;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonWriter;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

// Saves the current game state into a .json file
public class Save {
	private static int currentLevel;
	/*
	 * Calls save method which allows user to select location for save file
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

	/*
	 * Saves the current game state
	 */
	public static void save(Game game, String file) {
		try {
			Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(Tile.class, new TileTypeAdapter())
					.create();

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
	
	public static void setLevel(int level) {
		currentLevel = level;
	}
}

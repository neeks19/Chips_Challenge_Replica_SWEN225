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
	/*
	 * Saves the current game state
	 */
	public static void save(Game game) {
		try {
			Gson gson = new GsonBuilder()
					.setPrettyPrinting()
					.registerTypeAdapter(Tile.class, new TileTypeAdapter())
					.create();
			
			FileWriter writer = new FileWriter("src/main/resources/levels/save.json");
			
			DataStorage ds = new DataStorage();
			ds.setGame(game);
			gson.toJson(ds, writer);
			writer.close();
			
			System.out.println("Saved to src/main/resources/levels/save.json");
			
		} catch(IOException e) {
			System.out.println("Save Exception: " + e);
		}
	}
}

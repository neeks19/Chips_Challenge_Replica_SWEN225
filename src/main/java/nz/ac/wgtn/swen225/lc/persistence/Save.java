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
			JFileChooser fileChooser = new JFileChooser();
			fileChooser.setDialogTitle("Specify location to save file:");
			int userSelection = fileChooser.showSaveDialog(null);
			
			if (userSelection == JFileChooser.APPROVE_OPTION) {
				String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();

				if (!filePath.toLowerCase().endsWith(".json")) {
		            filePath += ".json";
		        }
				
				Gson gson = new GsonBuilder()
						.setPrettyPrinting()
						.registerTypeAdapter(Tile.class, new TileTypeAdapter())
						.create();
				
				FileWriter writer = new FileWriter(filePath);
				DataStorage ds = new DataStorage();
				
				ds.setGame(game);
				gson.toJson(ds, writer);
				writer.close();
				
				System.out.println(filePath);
				
			} else {
				System.out.println("Game not saved. ");
			}
			
		} catch(IOException e) {
			System.out.println("Save Exception: " + e);
		}
	}
}

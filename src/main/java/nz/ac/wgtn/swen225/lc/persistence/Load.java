package nz.ac.wgtn.swen225.lc.persistence;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

// Allows the user to load game given a .json file
public class Load {
	/*
	 * Returns a DataStorage class containing all relevant game information
	 */
	public DataStorage load(String file) {
		try {
			Gson gson = new GsonBuilder()
				    .registerTypeAdapter(Tile.class, new InstanceCreator<Tile>() {
						@Override
						public Tile createInstance(Type type) {
							return new FreeTile();
						}
				    })
				    .create();
			FileReader reader = new FileReader(file);
			
			DataStorage ds = gson.fromJson(reader, DataStorage.class);
			reader.close();

			return ds;
			
		} catch (IOException e) {
			System.out.println("Load Exception: " + e);
			
		}
		return null;
	}
	
	// temporary testing while fields arent fixed
	public static void main(String[] args) {
		Load load = new Load();
		DataStorage ds = load.load("src/resources/levels/save.json");
		System.out.println(ds.getGame());
		Game game = ds.getGame();
		System.out.println(game.getChap());
		System.out.println(game.getGameMaze());
		System.out.println(game.getChap().getInventory());
	}
}

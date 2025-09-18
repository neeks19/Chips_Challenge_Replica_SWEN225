package nz.ac.wgtn.swen225.lc.persistence;

import java.io.*;
import com.google.gson.Gson;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Maze;

// Allows the user to load game given a .json file
public class Load {
	private Game game;
	private Chap chap;
	private Maze maze;
	private Inventory inventory;
	
	public DataStorage load(String file) {
		try {
			Gson gson = new Gson();
			FileReader reader = new FileReader(file);
			
			DataStorage ds = gson.fromJson(reader, DataStorage.class);
			reader.close();
			
			this.game = ds.getGame();
			this.chap = ds.getChap();
			this.maze = ds.getMaze();
			this.inventory = ds.getInventory();
			
			return ds;
			
		} catch (IOException e) {
			System.out.println("Load Exception: " + e);
			
		}
		return null;
	}
	
	// temporary testing while fields arent fixed
	public static void main(String[] args) {
		Load load = new Load();
		DataStorage ds = load.load("levels\\save.json");
		System.out.println(ds.getGame());
		System.out.println(ds.getChap());
		System.out.println(ds.getMaze());
		System.out.println(ds.getInventory());
	}
}

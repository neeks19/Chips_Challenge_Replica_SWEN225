package nz.ac.wgtn.swen225.lc.persistence;

import java.io.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

// Saves the current game state into a .json file
public class Save {
	/*
	private Game game;
	private Chap chap;
	private Maze maze;
	private Inventory inventory;
	
	public Save(Game game, Chap chap) {
		this.game = game;
		this.chap = chap;
		this.maze = game.getGameMaze();
		this.inventory = chap.getInventory();
	}*/
	
	/*
	 * Saves the current game state
	 */
	public static void save(Game game) {
		try {
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			FileWriter writer = new FileWriter("src/resources/levels/save.json");
	
			DataStorage ds = new DataStorage();
			
			ds.setGame(game);
			ds.setChap(game.getChap());
			ds.setMaze(game.getGameMaze());
			ds.setInventory(game.getChap().getInventory());
			
			gson.toJson(ds, writer);
			writer.close();
			System.out.println("Saved to levels\\save.json");
			
		} catch(IOException e) {
			System.out.println("Save Exception: " + e);
		}
	}
	
	//testing 
	public static void main(String[] args) {
		Game game = new Game();
		Maze maze = game.getGameMaze();
		Tile[][] grid = maze.getTiles();
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				maze.setTile(i, j, new FreeTile());
			}
		}
		maze.setTile(1, 1, new TreasureTile());
		
		Save.save(game);
	}
	
}

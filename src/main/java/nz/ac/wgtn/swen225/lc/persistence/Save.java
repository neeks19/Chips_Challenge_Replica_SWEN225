package nz.ac.wgtn.swen225.lc.persistence;

import java.io.*;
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
	
	//testing 
	public static void main(String[] args) {
		
		Tile[][] grid = new Tile[7][7];
		
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				grid[i][j] = new FreeTile();
			}
		}
		grid[0][0] = new TreasureTile();
		grid[1][0] = new ExitLockTile();
		grid[2][0] = new ExitTile();
		grid[3][0] = new InfoFieldTile("test");
		grid[4][0] = new KeyTile(new Key(Colour.red));
		grid[5][0] = new LockedDoorTile(Colour.red);
		grid[6][0] = new WallTile();
		
		Inventory inv = new Inventory();
		Maze maze = new Maze(grid);
		Chap chap = new Chap(5,5,maze, inv);
		Game game = new Game(maze, chap);
		
		Save.save(game);
	}
	
}

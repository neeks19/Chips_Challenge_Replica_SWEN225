package nz.ac.wgtn.swen225.lc.persistence;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JFileChooser;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

// Allows the user to load game given a .json file
public class Load {
	/*
	 * Calls load method allows user to select save file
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
	
	/*
	 * Returns a DataStorage class containing all relevant game information
	 */
	public static DataStorage load(String file) {
		try {
			FileReader reader = new FileReader(file);
			JsonObject jsonObject = new Gson().fromJson(reader, JsonObject.class);
			reader.close();
			
			JsonObject gameObject = jsonObject.getAsJsonObject("game");
			JsonObject mazeObject = gameObject.getAsJsonObject("maze");
			
			JsonArray mazeGrid = mazeObject.getAsJsonArray("grid");
			Tile[][] grid = parseGrid(mazeGrid);
			
			//Mate added
			int initialChipCount = mazeObject.get("initialNumberOfChips").getAsInt();
			//End of code I added here
			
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
			ds.setGame(game);
			
			return ds;
			
		} catch (IOException e) {
			System.out.println("Load Exception: " + e);
			
		}
		return null;
	}
	
	/*
	 * Parses a tile array in the JSON file then returns it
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
	
	/*
	 * Parses an array list in the JSON file then returns it
	 */
	public static ArrayList<Actor> parseEnemies(JsonArray enemyArray) {
		if (enemyArray == null) {
			return null;
		}
		
		int rows = enemyArray.size();
		ArrayList<Actor> enemies = new ArrayList<>();
		for (int row = 0; row < rows; row++) {
			JsonObject enemyObject = enemyArray.get(row).getAsJsonObject();
			Enemy enemy = new Gson().fromJson(enemyObject, Enemy.class);
			enemies.add(enemy);
		}
		
		return enemies;
	}
	
	/*
	 * Returns a tile depending on the tile name in the JSON file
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
		
		switch (tileName){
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

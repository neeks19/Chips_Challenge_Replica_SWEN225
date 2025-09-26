package nz.ac.wgtn.swen225.lc.persistence;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

// Allows the user to load game given a .json file
public class Load {
	/*
	 * Returns a DataStorage class containing all relevant game information
	 */
	public static DataStorage load(String file) {
		try {
			/*Gson gson = new GsonBuilder()
				    .registerTypeAdapter(Tile.class, new InstanceCreator<Tile>() {
						@Override
						public Tile createInstance(Type type) {
							return getTileType(type);
						}
				    })
				    .create();*/
			
			FileReader reader = new FileReader(file);
			JsonObject jsonObject = new Gson().fromJson(reader, JsonObject.class);
			reader.close();
			
			JsonObject gameObject = jsonObject.getAsJsonObject("game");
			JsonObject mazeObject = gameObject.getAsJsonObject("maze");
			
			JsonArray mazeGrid = mazeObject.getAsJsonArray("grid");
			Tile[][] grid = parseGrid(mazeGrid);
			int numberOfChips = mazeObject.get("numberOfChips").getAsInt();
			
			JsonObject chapObject = gameObject.getAsJsonObject("chap");
			
			JsonObject chapInventory = chapObject.getAsJsonObject("inventory");
			JsonObject keysObject = chapInventory.getAsJsonObject("keys");
            int chipCount = chapInventory.get("chipCount").getAsInt();
			
			int chapX = chapObject.get("x").getAsInt();
            int chapY = chapObject.get("y").getAsInt();
			
            Inventory inv =  new Inventory();
            Maze maze = new Maze(grid);
            Chap chap = new Chap(chapX, chapY, maze, inv);
            Game game = new Game(maze, chap);
            
			DataStorage ds = new DataStorage();
			ds.setGame(game);
			
			return ds;
			
		} catch (IOException e) {
			System.out.println("Load Exception: " + e);
			
		}
		return null;
	}
	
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
	
	public static Tile getTileType(String tileName) {
		//String tileName = type.toString();
		
		switch (tileName){
			case "ExitLockTile":
				return new ExitLockTile();
				
			case "ExitTile":
				return new ExitTile();
				
			case "FreeTile":
				return new FreeTile();
				
			case "InfoTile":
				
			case "KeyTile":
				
			case "LockedDoorTile":
				
			case "TreasureTile":
				return new TreasureTile();
				
			case "WallTile":
				return new WallTile();
			
			default:
				return new FreeTile();
		}
			
	}
	
	// temporary testing while fields arent fixed
	public static void main(String[] args) {
		DataStorage ds = Load.load("src/resources/levels/save.json");
		System.out.println(ds.getGame());
		Game game = ds.getGame();
		//System.out.println(game.getChap());
		//System.out.println(game.getGameMaze());
		//System.out.println(game.getChap().getInventory());
	}
}

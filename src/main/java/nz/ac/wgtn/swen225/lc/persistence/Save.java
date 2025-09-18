package nz.ac.wgtn.swen225.lc.persistence;

import java.io.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Maze;

// Saves the current game state into a .json file
public class Save {
	private Game game;
	private Chap chap;
	private Maze maze;
	private Inventory inventory;
	
	public Save(Game game) {
		this.game = game;
		
		// thinking about getting other stuff through game
		//this.chap = game.getChap() 
		
		this.chap = new Chap(5, 5, this.game);
		this.maze = new Maze(10, 10, 5);
		this.inventory = new Inventory();
	}
	
	// Saves the current game state
	public void save() {
		try {
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			FileWriter writer = new FileWriter("levels\\save.json");
	
			DataStorage ds = new DataStorage();
			
			ds.setGame(game);
			ds.setChap(chap);
			ds.setMaze(maze);
			ds.setInventory(inventory);
			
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
		Save save = new Save(game);
		save.save();
		
	}
	
}

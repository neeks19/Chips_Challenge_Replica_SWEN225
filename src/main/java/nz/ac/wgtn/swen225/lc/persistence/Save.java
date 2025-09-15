package nz.ac.wgtn.swen225.lc.persistence;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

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
	}
	
	// Saves the current game state
	public void save() {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("save.json")));
			
			DataStorage ds = new DataStorage();
			
			ds.setGame(game);
			ds.setChap(chap);
			ds.setMaze(maze);
			ds.setInventory(inventory);
			
			oos.writeObject(ds);
			oos.close();
			
		} catch(IOException e) {
			System.out.println("Save Exception: " + e);
		}
	}
	
}

package nz.ac.wgtn.swen225.lc.persistence;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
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
	
	public void load() {
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("save.json")));
			
			DataStorage ds = (DataStorage) ois.readObject();
			
			this.game = ds.getGame();
			this.chap = ds.getChap();
			this.maze = ds.getMaze();
			this.inventory = ds.getInventory();
			
		} catch (IOException e) {
			System.out.println("Load Exception: " + e);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}

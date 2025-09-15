package nz.ac.wgtn.swen225.lc.persistence;

import java.io.Serializable;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Maze;

// Stores the data to be written into a json file
public class DataStorage implements Serializable {
	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = 1L;
	
	// Game state
	private Game game;
	private Chap chap;
	private Maze maze;
	private Inventory inventory;
	
	// Setter methods to update the data currently stored 
	public void setGame(Game game) {
		this.game = game;
	}
	
	public void setChap(Chap chap) {
		this.chap = chap;
	}
	
	public void setMaze(Maze maze) {
		this.maze = maze;
	}
	
	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}
	
	// Getter methods to return the data currently stored
	public Game getGame() {
		return game;
	}
	
	public Chap getChap() {
		return chap;
	}
	
	public Maze getMaze() {
		return maze;
	}
	
	public Inventory getInventory() {
		return inventory;
	}
}

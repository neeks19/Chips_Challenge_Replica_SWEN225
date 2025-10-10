package nz.ac.wgtn.swen225.lc.persistence;

import java.io.Serializable;

import nz.ac.wgtn.swen225.lc.domain.*;

// Stores the data to be written into a json file
public class DataStorage implements Serializable {
	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = 1L;

	// Game state
	private Game game;
	private transient Chap chap;
	private transient Maze maze;
	private transient Inventory inventory;
	private int level;

	// Setter methods to update the data currently stored
	public void setGame(Game game, int currentLevel) {
		this.game = game;
		this.chap = game.getChap();
		this.maze = game.getGameMaze();
		this.inventory = chap.getInventory();
		this.level = currentLevel;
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

	public void setLevel(int level) {
		this.level = level;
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

	public int getLevel() {
		return this.level;
	}
}

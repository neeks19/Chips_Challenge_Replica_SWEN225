package nz.ac.wgtn.swen225.lc.app;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Maze;
import nz.ac.wgtn.swen225.lc.persistence.DataStorage;
import nz.ac.wgtn.swen225.lc.persistence.Load;
import nz.ac.wgtn.swen225.lc.persistence.Save;

public class LevelHandler {
	 private Load l = new Load();
	 private Game g = new Game();
	 private Maze m = new Maze(10,10,10);
	 private Inventory inv = new Inventory();
	 private Chap c = new Chap(5,5, m, inv);
	 private Save s = new Save();
	 public boolean time = true;
	 private int level;
	 
	public Chap getC() {
		return c;
	}
	public Maze getM() {
		return m;
	}
	
	public void startLevel() {     	
		DataStorage d = l.load("src/resources/levels/level1.json");
		level = 0;
		setGame(d.getGame());
	    new GameScreen(new Game(), this);
	}
	

	public void loadGame() {
	    DataStorage d = l.load("src/resources/levels/level1.json");
	    level = 1;
	    setGame(d.getGame());
	    new GameScreen(d.getGame(), this);
	}
	
	public void level1() {
		DataStorage d = l.load("src/resources/levels/level1.json");
		level = 1;
		setGame(d.getGame());
    	new GameScreen(d.getGame(), this);
	}
	
	public void level2() {
		DataStorage d = l.load("src/resources/levels/level2.json");
		level = 2;
		setGame(d.getGame());
		new GameScreen(d.getGame(), this);
	}
	
	public void save() {
		s.save(g);
	}
	
	public Game game() { 
		return g;
		}
	public void setGame(Game g) {
		this.g = g;
	}
	
	public static void exit() {
		System.exit(0);
    }
	
	public int getLevel() { return level; }
	public int setLevel(int num) { level += num; return level; }
	


}
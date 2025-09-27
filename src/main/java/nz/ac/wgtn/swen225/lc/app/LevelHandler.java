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
	 
	public Chap getC() {
		return c;
	}
	public Maze getM() {
		return m;
	}
	
	public void startLevel(Game game) {
		new GameScreen(game);
	}
	
	
	public void startLevel() {     	
	    new GameScreen();
	    System.out.println("Level started");
	}
	

	public void loadGame() {
	    DataStorage d = l.load("src/resources/levels/level1.json");
	    System.out.println(d.getGame());
	    new GameScreen(d.getGame());
	}
	
	public void level1() {
		DataStorage d = l.load("src/resources/levels/level1.json");
    	new GameScreen(d.getGame());
	}
	
	public void level2() {
		l.load("src/resources/levels/level1.json");
	}
	
	public void save() {
		s.save(g);
	}
	
	public Game game() { 
		DataStorage d = l.load("src/resources/levels/level1.json");
		return d.getGame();
		}
	
	public static void exit() {
		System.exit(0);
    }
	


}
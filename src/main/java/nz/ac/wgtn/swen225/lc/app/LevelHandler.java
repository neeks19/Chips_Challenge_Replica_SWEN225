package nz.ac.wgtn.swen225.lc.app;

import java.io.File;
import nz.ac.wgtn.swen225.lc.persistence.*;
import nz.ac.wgtn.swen225.lc.domain.*;

import javax.swing.*;

public class LevelHandler {
	 Load l = new Load();
	 Game g = new Game();
	 Save s = new Save(g);
	
	public static void startLevel() {     	
	    new GameScreen();
	    System.out.println("Level started");
	}
	
	public void loadGame() {l.load("src/nz/ac/wgtn/swen225/lc/persistence");}
	public void level1() {l.load("src/nz/ac/wgtn/swen225/lc/persistence");}
	public void level2() {l.load("src/nz/ac/wgtn/swen225/lc/persistence");}
	public void save() {s.save();}
	
	public static void exit() {System.exit(0);}
}

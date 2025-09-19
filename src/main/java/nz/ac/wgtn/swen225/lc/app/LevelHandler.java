package nz.ac.wgtn.swen225.lc.app;

import nz.ac.wgtn.swen225.lc.persistence.*;
import nz.ac.wgtn.swen225.lc.domain.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class LevelHandler {
	 private Load l = new Load();
	 private Game g = new Game();
<<<<<<< HEAD
	 private Maze m = new Maze(10,10,10);
	 private Chap c = new Chap(5,5);
	 private Save s = new Save(g,c);
=======
	 private Save s = new Save(g);
	 private Maze m = new Maze(10,10,10);
	 private Chap c = new Chap(5,5);
>>>>>>> origin/appbranch
	 public boolean time = true;
	 
	public Chap getC() {
		return c;
	}
	public Maze getM() {
		return m;
	}
	
	
	public void startLevel() {     	
	    new GameScreen();
	    System.out.println("Level started");
	}
	
	public void loadGame() {l.load("src/nz/ac/wgtn/swen225/lc/persistence");}
	public void level1() {l.load("src/nz/ac/wgtn/swen225/lc/persistence");}
	public void level2() {l.load("src/nz/ac/wgtn/swen225/lc/persistence");}
	public void save() {s.save();}
	
	public static void exit() {System.exit(0);}
	


}

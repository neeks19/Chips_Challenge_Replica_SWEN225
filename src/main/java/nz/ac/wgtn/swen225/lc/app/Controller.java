package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
	Game g = new Game();
	Chap c = new Chap(0,0,g);
	LevelHandler levelHandler = new LevelHandler();
	private boolean isGamePaused = false;
	private Queue<KeyEvents> pressedKeys = new LinkedList<>();
	
	public void keyTyped(KeyEvent e) {}
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		if (!isGamePaused) {
			System.out.println(c.getX() + " " + c.getY() + "");
		
		    if (keyCode == KeyEvent.VK_W) { c.move(Direction.UP);   }
		    if (keyCode == KeyEvent.VK_A) { c.move(Direction.LEFT); }
		    if (keyCode == KeyEvent.VK_D) { c.move(Direction.RIGHT);}
	    	if (keyCode == KeyEvent.VK_S) { c.move(Direction.DOWN); }
		
		    if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
		    	exit();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
		    	LevelHandler levelHandler = new LevelHandler();
		    	levelHandler.save();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_R) {
		    	LevelHandler levelHandler = new LevelHandler();
		    	levelHandler.loadGame();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
		    	LevelHandler levelHandler = new LevelHandler();
		    	levelHandler.level1();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
		    	LevelHandler levelHandler = new LevelHandler();
		    	levelHandler.level2();
		    }
	    }
		
		if (keyCode == KeyEvent.VK_SPACE) {
			if (!isGamePaused) {
	    		isGamePaused = true;
			}
		}
		if (keyCode == KeyEvent.VK_ESCAPE) {
			if (isGamePaused) {
		    	isGamePaused = false;
			}
		}
		
	}
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
}

record KeyEvents(int keyCode, long time) {}

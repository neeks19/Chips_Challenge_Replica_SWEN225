package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.*;
import nz.ac.wgtn.swen225.lc.recorder.*;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
<<<<<<< HEAD
	private GameScreen screen;
	private Recorder r = new Recorder();
	
	public Controller(GameScreen screen) {
		this.screen = screen;
	}
	public Controller() {}
=======
>>>>>>> origin/appbranch
	private boolean isGamePaused = false;
	private LevelHandler l = new LevelHandler();
	private Chap c = l.getC();
	private Maze m = l.getM();
	private boolean time = true;
	
	public boolean getTime() {return time;}
	
	public void keyTyped(KeyEvent e) {}
	
	public void keyPressed(KeyEvent e) {
		
		int keyCode = e.getKeyCode();
		if (!isGamePaused) {
<<<<<<< HEAD
			r.recordAction(keyCode, screen.getUpdate());
=======
>>>>>>> origin/appbranch
		
		    if (keyCode == KeyEvent.VK_W) { c.move(Direction.UP,m);   }
		    if (keyCode == KeyEvent.VK_A) { c.move(Direction.LEFT,m); }
		    if (keyCode == KeyEvent.VK_D) { c.move(Direction.RIGHT,m);}
	    	if (keyCode == KeyEvent.VK_S) { c.move(Direction.DOWN,m); }
		
		    if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
		    	r.stopRecording();
		    	exit();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
		    	l.save();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_R) {
		    	l.loadGame();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
		    	l.level1();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
		    	l.level2();
		    }
	    }
		
		if (keyCode == KeyEvent.VK_SPACE) {
			if (!isGamePaused) {
	    		isGamePaused = true;
	    		time = false;
<<<<<<< HEAD
	    		r.stopRecording();
=======
>>>>>>> origin/appbranch
			}
		}
		if (keyCode == KeyEvent.VK_ESCAPE) {
			if (isGamePaused) {
		    	isGamePaused = false;
		    	time = true;
<<<<<<< HEAD
		    	r.startRecording();
=======
>>>>>>> origin/appbranch
			}
		}
		
	}
	
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
}
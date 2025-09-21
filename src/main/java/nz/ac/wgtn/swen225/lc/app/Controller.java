package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.*;
import nz.ac.wgtn.swen225.lc.recorder.*;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
	private GameScreen screen;
	private Recorder r;
	private Game g;
	private MazeView w;
	
	public Controller(GameScreen screen, MazeView w) {
			this.screen = screen;
			this.g = screen.getGame();
			this.w = w;
			this.r = screen.getRecorder();
			
	}
	public Controller() {}
	private boolean isGamePaused = false;
	LevelHandler l = new LevelHandler();
	private boolean time = true;
	
	public boolean getTime() {return time;}
	
	public void keyTyped(KeyEvent e) {}
	
	public void keyPressed(KeyEvent e) {
		
		int keyCode = e.getKeyCode();
		if (!isGamePaused) {
				r.recordAction(keyCode, (screen.getUpdate()));

		    if (keyCode == KeyEvent.VK_W) { screen.getGame().getChap().move(Direction.UP,screen.getGame().getGameMaze());   }
		    if (keyCode == KeyEvent.VK_A) { screen.getGame().getChap().move(Direction.LEFT,screen.getGame().getGameMaze()); }
		    if (keyCode == KeyEvent.VK_D) { screen.getGame().getChap().move(Direction.RIGHT,screen.getGame().getGameMaze());}
	    if (keyCode == KeyEvent.VK_S) { screen.getGame().getChap().move(Direction.DOWN,screen.getGame().getGameMaze());}
	    w.repaint();
	    	
		    if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
		    	r.stopRecording();
		    	exit();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
		    	//l.save();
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
	    		r.stopRecording();
	    		System.out.println(r.getC().getA());
			}
		}
		if (keyCode == KeyEvent.VK_ESCAPE) {
			if (isGamePaused) {
		    	isGamePaused = false;
		    	time = true;
		    	r.continueRecording();
			}
		}
		
	}
	
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
}
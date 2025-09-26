package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.*;
import nz.ac.wgtn.swen225.lc.recorder.*;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
	SoundManager s = new SoundManager();
	private GameScreen screen;
	private Recorder r;
	private MazeView w;
	
	public Controller(GameScreen screen, MazeView w) {
			this.screen = screen;
			this.w = w;
			this.r = screen.getRecorder();
			
	}
	public Controller() {}
	private boolean isGamePaused = false;
	private boolean isGameRecording = false;
	LevelHandler l = new LevelHandler();
	private boolean time = true;
	
	public boolean getTime() {return time;}
	
	public void keyTyped(KeyEvent e) {}
	
	/*
	 * if a key is pressed perform an action based on the key
	 * keys with 'ctrl' are not movement based actions
	 */
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		if (!isGamePaused || !isGameRecording) {
				r.recordAction(keyCode, (screen.getUpdate()));

		    if (keyCode == KeyEvent.VK_W) {s.playPickup(); screen.getGame().getChap().move(Direction.UP,screen.getGame().getGameMaze());   }
		    if (keyCode == KeyEvent.VK_A) {s.playMove(); screen.getGame().getChap().move(Direction.LEFT,screen.getGame().getGameMaze()); }
		    if (keyCode == KeyEvent.VK_D) {s.playMove(); screen.getGame().getChap().move(Direction.RIGHT,screen.getGame().getGameMaze());}
	    if (keyCode == KeyEvent.VK_S) {s.playMove(); screen.getGame().getChap().move(Direction.DOWN,screen.getGame().getGameMaze());}
	    w.repaint();
	    	
		    if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
		    	r.stopRecording();
		    	exit();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
		    	screen.save();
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
	    		
			}
		}
		if (keyCode == KeyEvent.VK_ESCAPE) {
			if (isGamePaused) {
		    	isGamePaused = false;
		    	time = true;
		    	r.continueRecording();
			}
		}
			
		if (keyCode == KeyEvent.VK_J) {
			isGameRecording = true;
			screen.resetTimer();
		}
	}
	
	public void playRecording(Recording current) {
	    if (current.getActions().isEmpty()) { isGameRecording = false; return; }

	    if (screen.getUpdate() >= current.getActions().get(0).getTick()) {
	        System.out.println("\n\n\n\n" + current.getActions());
	        int keyCode = current.getActions().remove(0).getType();
	        if (keyCode == KeyEvent.VK_W) {s.playPickup(); screen.getGame().getChap().move(Direction.UP,screen.getGame().getGameMaze());   }
		    if (keyCode == KeyEvent.VK_A) {s.playMove(); screen.getGame().getChap().move(Direction.LEFT,screen.getGame().getGameMaze()); }
		    if (keyCode == KeyEvent.VK_D) {s.playMove(); screen.getGame().getChap().move(Direction.RIGHT,screen.getGame().getGameMaze());}
	    if (keyCode == KeyEvent.VK_S) {s.playMove(); screen.getGame().getChap().move(Direction.DOWN,screen.getGame().getGameMaze());}
	    }
	}
	
	public boolean isRecording() {
		return isGameRecording;
	}
	
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
}
package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.*;
import nz.ac.wgtn.swen225.lc.recorder.*;
import java.util.*;

import javax.swing.JOptionPane;

import java.awt.event.*;

public class Controller implements KeyListener {
	SoundManager s = new SoundManager();
	private GameScreen screen;
	private Recorder r;
	private MazeView w;
	private LevelHandler level;
	
	public Controller(GameScreen screen, MazeView w) {
			this.screen = screen;
			this.w = w;
			this.r = screen.getRecorder();
			this.level = screen.getLevel();
	}

	public Controller(GameScreen screen, MazeView w, Boolean isRecordedLevel) {
		this.screen = screen;
		this.w = w;
		this.r = screen.getRecorder();
		System.out.println(isRecordedLevel);
		if(isRecordedLevel) {
			w.repaint();
		}
	}

	public Controller() {}
	private boolean isGamePaused = false;
	private boolean isRecordingPlaying = false;
	private boolean time = true;
	public boolean getTime() { return time; }
	public void keyTyped(KeyEvent e) {}
	
	/*
	 * if a key is pressed perform an action based on the key
	 * keys with 'ctrl' are not movement based actions
	 */
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		if (!screen.getIsRecordedLevel()) {
			
			if (!isGamePaused && !screen.moved()) {
			screen.setMoved(true);
			if (r.getCurrent().getActions().isEmpty()) { 
				//TODO
				//set GameScreens game object to be the state of the game at the first move
			}
			r.recordAction(keyCode, (screen.getUpdate()));
				//movements for character
		    if (keyCode == KeyEvent.VK_W) {
		    	s.playLockedDoor();
		        screen.getGame().getChap().move
		        (Direction.UP,screen.getGame().getGameMaze());   
		    }
		    
	        if (keyCode == KeyEvent.VK_A) {
		    	s.playMove();
		        screen.getGame().getChap().move(Direction.LEFT,screen.getGame().getGameMaze()); 
		    }
		    
		    if (keyCode == KeyEvent.VK_D) {
		    	s.playMove();
		        screen.getGame().getChap().move(Direction.RIGHT,screen.getGame().getGameMaze());
		    }
		    
	        if (keyCode == KeyEvent.VK_S) {
	        	s.playMove();
	            screen.getGame().getChap().move(Direction.DOWN,screen.getGame().getGameMaze());
	        }
			}
	        
	    //redraw the screen
	    w.repaint();
	    	
		    if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
		    	r.stopRecording();
		    	exit();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
		    	screen.save();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_R) {
		    	level.loadGame();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
		    	level.setLevel(1);
		    	screen.getGameTimer().restart();
		    	screen.setCurrent(0);
		    	screen.newGame(level.changeLevel(level.getLevel()));
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
		    	level.setLevel(2);
		    	screen.getGameTimer().restart();
		    	screen.setCurrent(0);
		    	screen.newGame(level.changeLevel(level.getLevel()));
		    }
		}
		
		if (keyCode == KeyEvent.VK_SPACE) {
			if (!isGamePaused) {
	    		isGamePaused = true;
	    		time = false;
	    		JOptionPane.showMessageDialog(
	    			    null,
	    			    "Game Paused",
	    			    "Press 'esc' to continue",
	    			    JOptionPane.INFORMATION_MESSAGE
	    			);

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
			isRecordingPlaying = true;
			screen.resetTimer();
		}
		if (keyCode == KeyEvent.VK_O && isRecordingPlaying) {screen.changeTimer(screen.getTimer()/2); }
		if (keyCode == KeyEvent.VK_P && isRecordingPlaying) {screen.changeTimer(screen.getTimer()*2); }
	}
	
	public void playAction(int keyCode) {
	        //move up
	        if (keyCode == KeyEvent.VK_W) {
	        	s.playMove(); 
	        	screen.getGame().getChap().move(Direction.UP,screen.getGame().getGameMaze());   
	        }
	        //move left
		    if (keyCode == KeyEvent.VK_A) {
		    	s.playMove();
		    	screen.getGame().getChap().move(Direction.LEFT,screen.getGame().getGameMaze()); 
		    }
		    //move right
		    if (keyCode == KeyEvent.VK_D) {
		    	s.playMove(); 
		    	screen.getGame().getChap().move(Direction.RIGHT,screen.getGame().getGameMaze());
		    }
		    //move down
	        if (keyCode == KeyEvent.VK_S) {
	        	s.playMove(); 
	        	screen.getGame().getChap().move(Direction.DOWN,screen.getGame().getGameMaze());
	        }
	        
	        w.repaint();
	    }
	
	public boolean isRecordingPlaying() {
		return isRecordingPlaying;
	}
	
	public void setRecordingPlaying(boolean b) {
		this.isRecordingPlaying = b;
	}
	
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
	
	public void setTime(boolean b) { this.time = b; }
	
}
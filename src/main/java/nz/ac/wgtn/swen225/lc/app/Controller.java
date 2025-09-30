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
	RecordingPlayer rp = new RecordingPlayer();
	
	public Controller(GameScreen screen, MazeView w) {
			this.screen = screen;
			this.w = w;
			this.r = screen.getRecorder();
	}

	public Controller(GameScreen screen, MazeView w, Boolean isRecordedLevel) {
		this.screen = screen;
		this.w = w;
		this.r = screen.getRecorder();
		System.out.println(isRecordedLevel);
		if(isRecordedLevel) {
			Recording record = screen.getRecordingToPlay();
			RecordingPlayer rp = new RecordingPlayer();
			w.repaint();
		}
	}

	public Controller() {}
	private boolean isGamePaused = false;
	private boolean isRecordingPlaying = false;
	LevelHandler l = new LevelHandler();
	private boolean time = true;
	public boolean getTime() { return time; }
	public void keyTyped(KeyEvent e) {}
	
	/*
	 * if a key is pressed perform an action based on the key
	 * keys with 'ctrl' are not movement based actions
	 */
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		if (!isGamePaused && !screen.getIsRecordedLevel()) {
			
			if (r.getCurrent().getActions().isEmpty()) { 
				//TODO
				//set GameScreens game object to be the state of the game at the first move
			}
			r.recordAction(keyCode, (screen.getUpdate()));
				//movements for character
		    if (keyCode == KeyEvent.VK_W) {
		    	s.playMove();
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
		    	l.loadGame();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
		    	screen.dispose();
		    	screen.getGameTimer().stop();
		    	screen.resetTimer();
		    	l.level1();
		    }
		    if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
		    	screen.dispose();
		    	screen.getGameTimer().stop(); 
		    	screen.resetTimer();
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
			isRecordingPlaying = true;
			screen.resetTimer();
		}
		if (keyCode == KeyEvent.VK_O && isRecordingPlaying) {screen.changeTimer(screen.getTimer()/2); }
		if (keyCode == KeyEvent.VK_P && isRecordingPlaying) {screen.changeTimer(screen.getTimer()*2); }
	}
	
	public void playRecording(Recording current) {
		System.out.println(current.getActions());
	    if (current.getActions().isEmpty()) { 
	    	screen.changeTimer(100); 
	        setRecordingPlaying(false); 
	        return;
	    }
	    //list was created in order from lowest tick to highest tick
	    //if current game tick == the the tick of the index 0 item in list. play that item
	    System.out.println(screen.getUpdate() + "\n" + current.getActions().get(0).getTick());
	    if (screen.getUpdate() >= current.getActions().get(0).getTick()) {
	    	System.out.println(current.getActions());
	        int keyCode = current.getActions().remove(0).getType();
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
	    }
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
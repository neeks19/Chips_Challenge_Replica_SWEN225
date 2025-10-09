package nz.ac.wgtn.swen225.lc.recorder;

import javax.swing.Timer;

import nz.ac.wgtn.swen225.lc.app.Controller;
import nz.ac.wgtn.swen225.lc.app.TimerLogic;
import nz.ac.wgtn.swen225.lc.app.GameScreen;
import nz.ac.wgtn.swen225.lc.app.LevelHandler;

/**
 * Class to control playing the recording
 */
public class RecordingPlayer {
	Recorder r;
	boolean isPlaying;
	private int currentTick;
	private int currentIndex;
	private Recording currentRecording;
	private Controller c;
	private GameScreen gs;
	private TimerLogic timerLogic;
	
	/**
	 * constructor for recordingPlayer
	 * @param gs, gets gameScreen to get controller and timer
	 */
	public RecordingPlayer(GameScreen gs) {
		isPlaying = false;
		this.gs = gs;
		this.c = gs.getController();
		this.timerLogic = gs.getTimerLogic();
	}
	public RecordingPlayer() {
		isPlaying = false;
	}
	
	/**
	 * plays the recording
	 * @param record, plays this recording
	 */
	public void playRecording(Recording record) {
		isPlaying = true;
		currentRecording = record;
		currentIndex = 0;
	}
	
	/**
	 * is called every tick to play actions accordingly
	 */
	public void update() {
		if(!isPlaying || currentRecording == null) {return;}
		
		if(currentIndex >= currentRecording.getActions().size()) {
			isPlaying = false;
			return;
		}
		
		int currentGameTick = timerLogic.getTick();
		if(currentIndex < currentRecording.getActions().size()
				&& currentRecording.getActions().get(currentIndex).getTick() <= currentGameTick) {
			int action = currentRecording.getActions().get(currentIndex).getType();
			c.playAction(action);
			currentIndex++;
		}
	}
	
	/**
	 * speeds up the timer by 2x
	 */
	public void speedUp() {
		Timer timer = timerLogic.getGameTimer();
		int currentDelay = timer.getDelay();
		int newDelay = Math.max(30, currentDelay / 2);
		timer.setDelay(newDelay);
	}
	
	/**
	 * slows down timer by /2
	 */
	public void slowDown(){
		Timer timer = timerLogic.getGameTimer();
		int currentDelay = timer.getDelay();
		int newDelay = Math.min(1000, currentDelay * 2);
		timer.setDelay(newDelay);
	}
	
	/**
	 * plays the next move
	 */
	public void stepForward() {
	    if (currentRecording == null || currentIndex >= currentRecording.getActions().size()) {
	        return; 
	    }
	    
	    
	    int nextActionTick = currentRecording.getActions().get(currentIndex).getTick();
	    
	    TimerLogic timerLogic = gs.getTimerLogic();
	    int currentGameTick = timerLogic.getTick();
	    
	    while (currentGameTick < nextActionTick) {
	        timerLogic.incrementTick();
	        currentGameTick = timerLogic.getTick();
	    }

	    int action = currentRecording.getActions().get(currentIndex).getType();
	    c.playAction(action);
	    currentIndex++;
	    
	    gs.getMazeView().repaint();
	}
	
	/**
	 * plays previous move
	 */
	public void stepBackward() {
	    if (currentIndex <= 0) return;

	    LevelHandler levelHandler = gs.getLevel();
	    int currentLevel = currentRecording.getLevel();
	    
	    gs.newGame(levelHandler.changeLevel(currentLevel));
	    gs.getMazeView().updateGame(gs.getGame());
	    
	    currentIndex--;

	    //replay all actions
	    int targetIndex = currentIndex;
	    currentIndex = 0;
	    
	    for (int i = 0; i < targetIndex; i++) {
	        int action = currentRecording.getActions().get(i).getType();
	        c.playAction(action);
	        currentIndex++;
	    }

	    //set the timer to match the current recording position
	    TimerLogic timerLogic = gs.getTimerLogic();
	    if (currentIndex > 0) {
	        int timeAtStep = currentRecording.getActions().get(currentIndex).getTick();
	        
	        int adjustedTick = timeAtStep;
	        if (levelHandler.getLevel() == 2 && timeAtStep >= 6000) {
	            adjustedTick = timeAtStep - 6000;
	        }
	        
	        int ticksPerSecond = 1000 / timerLogic.getTimer();
	        int seconds = adjustedTick / ticksPerSecond;
	        int remainderTicks = adjustedTick % ticksPerSecond;
	        
	        timerLogic.setCurrent(seconds);
	        timerLogic.setTick(remainderTicks);
	    } else {
	        timerLogic.setCurrent(0);
	        timerLogic.resetTimer();
	    }
	    
	    //update display
	    gs.getTimerLabel().setText("Level: " + levelHandler.getLevel() + " " + "Time: " + (60 - timerLogic.getCurrent()) + "s");
	    gs.getInventoryDisplay().updateInventory(gs.getInventory(), gs.getGame());
	    gs.getMazeView().repaint();
	}
	
	/**
	 * pause and play to stop and start the recording
	 */
	public void pause() {
		Timer timer = timerLogic.getGameTimer();
		timer.stop();
		isPlaying = false;
	}
	public void play() {
		Timer timer = timerLogic.getGameTimer();
		timer.start();
		isPlaying = true;
	}
	
	/**
	 * setters and getters for recording
	 */
	public boolean isPlaying() {
		return isPlaying;
	}
	public void stopPlaying() {
		isPlaying = false;
	}
	public void continuePlaying() {
		isPlaying = true;
	}
	public int getCurrentIndex() {
		return currentIndex;
	}
	public void setCurrentIndex(int currentIndex) {
		this.currentIndex = currentIndex;
	}
	public int getCurrentTick() {
		return currentTick;
	}
	public void setCurrentTick(int currentTick) {
		this.currentTick = currentTick;
	}
}

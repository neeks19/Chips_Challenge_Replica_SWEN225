package nz.ac.wgtn.swen225.lc.recorder;

import javax.swing.Timer;

import nz.ac.wgtn.swen225.lc.app.Controller;
import nz.ac.wgtn.swen225.lc.app.TimerLogic;
import nz.ac.wgtn.swen225.lc.app.GameScreen;

public class RecordingPlayer {
	Recorder r;
	boolean isPlaying;
	private int currentTick;
	private int currentIndex;
	private Recording currentRecording;
	private Controller c;
	private GameScreen gs;
	private TimerLogic timerLogic;
	
	public RecordingPlayer(GameScreen gs) {
		isPlaying = false;
		this.gs = gs;
		this.c = gs.getController();
		this.timerLogic = gs.getTimerLogic();
	}
	public RecordingPlayer() {
		isPlaying = false;
	}
	
	public void playRecording(Recording record) {
		isPlaying = true;
		currentRecording = record;
		currentIndex = 0;
	}
	
	public void update() {
		if(!isPlaying || currentRecording == null) {return;}
		
		if(currentIndex >= currentRecording.getActions().size()) {
			isPlaying = false;
			return;
		}
		
		int currentGameTick = timerLogic.getTick();
		while(currentIndex < currentRecording.getActions().size()
				&& currentRecording.getActions().get(currentIndex).getTick() <= currentGameTick) {
			int action = currentRecording.getActions().get(currentIndex).getType();
			c.playAction(action);
			currentIndex++;
		}
	}
	
	public void speedUp() {
		Timer timer = timerLogic.getGameTimer();
		int currentDelay = timer.getDelay();
		int newDelay = Math.max(30, currentDelay / 2);
		timer.setDelay(newDelay);
	}
	
	public void slowDown(){
		Timer timer = timerLogic.getGameTimer();
		int currentDelay = timer.getDelay();
		int newDelay = Math.min(1000, currentDelay * 2);
		timer.setDelay(newDelay);
	}
	
	public void pause() {
		Timer timer = timerLogic.getGameTimer();
		timer.stop();
	}
	
	public void play() {
		Timer timer = timerLogic.getGameTimer();
		timer.start();
	}
	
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

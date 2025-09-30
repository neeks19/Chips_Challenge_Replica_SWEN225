package nz.ac.wgtn.swen225.lc.recorder;

public class RecordingPlayer {
	Recorder r;
	boolean isPlaying;
	
	public RecordingPlayer() {isPlaying = false;}
	
	public void playRecording(Recording record) {
		isPlaying = true;
	}
	
	public boolean isPlaying() {
		return isPlaying;
	}
}

package nz.ac.wgtn.swen225.lc.app;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Maze;
import nz.ac.wgtn.swen225.lc.domain.SoundEventListener;
import nz.ac.wgtn.swen225.lc.persistence.DataStorage;
import nz.ac.wgtn.swen225.lc.persistence.Load;
import nz.ac.wgtn.swen225.lc.persistence.Save;
import nz.ac.wgtn.swen225.lc.recorder.Recorder;
import nz.ac.wgtn.swen225.lc.recorder.Recording;
import nz.ac.wgtn.swen225.lc.renderer.SoundManager;

public class LevelHandler {
	 private Load l = new Load();
	 private Game g;
	 private Maze m = new Maze(10,10,10);
	 private Inventory inv = new Inventory();
	 private Chap c = new Chap(5,5, m, inv);
	 private Save s = new Save();
	 public boolean time = true;
	 private int level;
	 public boolean isARecording = false;
	 private final SoundManager sound = new SoundManager();
	 private final SoundEventListener soundListener = new SoundEventListener() {
		    @Override public void playMove() { sound.playMove(); }
		    @Override public void playWin() { sound.playWin(); }
		    @Override public void playPickup() { sound.playPickup(); }
		    @Override public void playKeyPickup() { sound.playKeyPickup(); }
		    @Override public void playOpenDoor() { sound.playOpenDoor(); }
		    @Override public void playLockedDoor() { sound.playLockedDoor(); }
		    @Override public void playStung() { sound.playStung(); }
	 };
	 
	public void stopAmbient() {
		sound.stopAmbient();
	}
		
	private void attachSoundToGame(Game game) {
		if (game == null) return;
		game.setSoundEventListener(soundListener);
        if (game.getGameMaze() == null) return;
        game.getGameMaze().setSoundEventListener(soundListener);
	}

	public Chap getC() {
		return c;
	}
	public Maze getM() {
		return m;
	}

	public void startRecordedLevel() {
		isARecording = true;
		Recording record = Recorder.loadRecordingFromFile();
		int level = record.getLevel();
		DataStorage d;
		
		switch(level) {
			case 0:
				d = l.load("src/main/resources/levels/level1.json");
				break;
			case 1:
				d = l.load("src/main/resources/levels/level2.json");
				break;
			case 2:
				d = l.load("src/main/resources/levels/level3.json");
				break;
			default:
				d = l.load("src/main/resources/levels/level1.json");
				break;
		}
		Recorder r = new Recorder();
		r.setCurrent(record);
		setGame(d.getGame());
		new GameScreen(game(), this, isARecording, record);
		isARecording = false;
	}
	
	public void startLevel() {
		DataStorage d = l.load("src/main/resources/levels/level1.json");
		level = 0;
		setGame(d.getGame());
		attachSoundToGame(d.getGame());
		sound.stopAmbient();
		sound.playAmbient();
	    new GameScreen(game(), this);
		isARecording = false;
	}
	

	public void loadGame() {
	    DataStorage d = l.load("src/main/resources/levels/save.json");
	    level = 1;
	    setGame(d.getGame());
	    attachSoundToGame(d.getGame());
	    new GameScreen(game(), this);
		isARecording = false;
	}
	
	public Game level1() {
		DataStorage d = l.load("src/main/resources/levels/level2.json");
		level = 1;
		setGame(d.getGame());
		attachSoundToGame(d.getGame());
    	return game();
	}
	
	public Game level2() {
		DataStorage d = l.load("src/main/resources/levels/level2.json");
		level = 2;
		setGame(d.getGame());
		attachSoundToGame(d.getGame());
		return game();
	}
	
	public Game level3() {
		DataStorage d = l.load("src/main/resources/levels/level3.json");
		level = 2;
		setGame(d.getGame());
		return game();
	}
	
	public void save() {
		s.save(g);
	}
	
	public Game game() { 
		return g;
		}
	public void setGame(Game g) {
		this.g = g;
	}
	
	public static void exit() {
		System.exit(0);
    }
	
	public int getLevel() { return level; }
	public int setLevel(int num) { level += num; return level; }
	


}
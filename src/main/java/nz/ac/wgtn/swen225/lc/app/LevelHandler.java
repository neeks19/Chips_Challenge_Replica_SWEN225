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

/**
 * holds the levels and is used to save, load, record and play recorded levels
 * holds the sounds to play.
 * 
 * @author Tomuri Keane, Student ID: 300662230
 */
public class LevelHandler {
  private Load load = new Load();
  private Game game;
  private Maze maze = new Maze(10, 10, 10);
  private Inventory inv = new Inventory();
  private Chap chap = new Chap(5, 5, maze, inv);
  private Save save = new Save();
  public boolean time = true;
  private int level = 1;
  public boolean isaRecording = false;
  private DataStorage data;
  private final SoundManager sound = new SoundManager();
  private final SoundEventListener soundListener = new SoundEventListener() {
    @Override
    public void playMove() {
      sound.playMove();
    }

    @Override
    public void playWin() {
      sound.playWin();
    }

    @Override
    public void playPickup() {
      sound.playPickup();
    }

    @Override
    public void playKeyPickup() {
      sound.playKeyPickup();
    }

    @Override
    public void playOpenDoor() {
      sound.playOpenDoor();
    }

    @Override
    public void playLockedDoor() {
      sound.playLockedDoor();
    }

    @Override
    public void playStung() {
      sound.playStung();
    }

    @Override
    public void playAmbient() {
      sound.playAmbient();
    }

  };
  
  /**
   * stop the game sound from playing.
   */
  public void stopAmbient() {
    sound.stopAmbient();
  }

  private void attachSoundToGame(Game game) {
    if (game == null) {
      return;
    }
    game.setSoundEventListener(soundListener);
    if (game.getGameMaze() == null) {
      return;
    }
    game.getGameMaze().setSoundEventListener(soundListener);
  }

  public Chap getC() {
    return chap;
  }

  public Maze getM() {
    return maze;
  }

  /**
   * load the recorded level and then create new GameScreen with the recording.
   */
  public void startRecordedLevel() {
    isaRecording = true;
    Recording record = Recorder.loadRecordingFromFile();
    this.level = record.getLevel();
    data = load.load("src/main/resources/levels/level" + (level) + ".json");
    Recorder r = new Recorder();
    r.setCurrent(record);
    setGame(data.getGame());
    attachSoundToGame(game());
    GameScreen s = new GameScreen(game(), this, isaRecording, record);
    isaRecording = false;
  }

  /**
   * start game from the first level.
   */
  public void startLevel() {

    DataStorage d = load.load("src/main/resources/levels/level1.json");
    level = getLevel();
    setGame(d.getGame());
    attachSoundToGame(d.getGame());
    sound.playAmbient();
    new GameScreen(game(), this);
    isaRecording = false;
  }

  /**
   * load a saved level from persistence.
   */
  public void loadGame(GameScreen screen) {
    data = load.loadSave();
    System.out.println(data.getGame());
    if (data != null) {
      level = data.getLevel() ;
      setGame(data.getGame());
      attachSoundToGame(data.getGame());
      sound.playAmbient();
      new GameScreen(game(), this);
      isaRecording = false;
      screen.dispose();
    }
    
    
  }

  /**
   * used to change the current level by changing GameScreens Game.
   *
   * @param num   new level number
   * @return Game holds game state
   */
  public Game changeLevel(int num) {
    String s = "src/main/resources/levels/level" + (num) + ".json";
    DataStorage d = load.load(s);
    level = num;
    setGame(d.getGame());
    attachSoundToGame(d.getGame());
    return game();
  }

  /**
   * use persistence to save the game.
   */
  public void save() {
    save.setLevel(getLevel());
    save.selectSave(game);
  }

  /**
   * get the current game.
   *
   * @return game
   */
  public Game game() {
    return game;
  }

  public void setGame(Game g) {
    this.game = g;
  }

  /**
   * exit the entire program.
   */
  public static void exit() {
    System.exit(0);
  }

  public int getLevel() {
    return level;
  }

  public void setLevel(int num) {
    level = num;
  }

  public SoundEventListener getSound() {
    return soundListener;
  }
  
  public DataStorage getData() {
    DataStorage s = new DataStorage();
    s = data;
    data = null;
    return s;
    
  }

}

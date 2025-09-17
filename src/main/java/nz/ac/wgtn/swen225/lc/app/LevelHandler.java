package nz.ac.wgtn.swen225.lc.app;

import java.io.File;

import javax.swing.*;

public class LevelHandler {
	
	public static void startLevel() {     	
	    new GameScreen();
	    System.out.println("Level started");
	}
	
	public static void loadGame() {
    	JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File("src/nz/ac/wgtn/swen225/lc"));
        int result = fileChooser.showOpenDialog(null);
    	System.out.println("Choose level to load");
	}
	
	public static void save() {}
	public static void level1() {}
	public static void level2() {}
	
	public static void exit() {System.exit(0);}
}

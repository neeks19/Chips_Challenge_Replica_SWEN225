package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
	Game g = new Game();
	Chap c = new Chap(0,0,g);
	private boolean isGamePaused = false;
	private Queue<KeyEvents> pressedKeys = new LinkedList<>();
	
	public void keyTyped(KeyEvent e) {}
	public void keyPressed(KeyEvent e) {
		System.out.println(c.getX() + " " + c.getY() + "");
		int keyCode = e.getKeyCode();
		
		if (keyCode == KeyEvent.VK_W) {
			System.out.println(c.getX() + " " + c.getY() + "ss");
			c.move(Direction.UP);
		}
		if (keyCode == KeyEvent.VK_A) {
			c.move(Direction.LEFT);
		}
		if (keyCode == KeyEvent.VK_D) {
			c.move(Direction.RIGHT);

		}
		if (keyCode == KeyEvent.VK_S) {
			c.move(Direction.DOWN);
		}
		
		
		if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
			exit();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
			LevelHandler.save();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_R) {
			LevelHandler.loadGame();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
			LevelHandler.level1();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
			LevelHandler.level2();
		}
		if (keyCode == KeyEvent.VK_SPACE) {
			isGamePaused = true;
		}
		if (keyCode == KeyEvent.VK_ESCAPE) {
			isGamePaused = false;
		}
	}
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
}

record KeyEvents(int keyCode, long time) {}

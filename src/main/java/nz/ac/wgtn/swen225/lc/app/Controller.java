package nz.ac.wgtn.swen225.lc.app;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
	private boolean isGamePaused = false;
	private Queue<KeyEvents> pressedKeys = new LinkedList<>();
	
	public void keyTyped(KeyEvent e) {}
	public void keyPressed(KeyEvent e) {}
	public void keyReleased(KeyEvent e) {}
}

record KeyEvents(int keyCode, long time) {}

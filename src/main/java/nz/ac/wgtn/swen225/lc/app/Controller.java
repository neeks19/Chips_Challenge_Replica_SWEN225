package nz.ac.wgtn.swen225.lc.app;
import nz.ac.wgtn.swen225.lc.domain.*;
import java.util.*;
import java.awt.event.*;

public class Controller implements KeyListener {
	private boolean isGamePaused = false;
	private Queue<KeyEvents> pressedKeys = new LinkedList<>();
	
	public void keyTyped(KeyEvent e) {}
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		
		if (keyCode == KeyEvent.VK_W) {
		}
		if (keyCode == KeyEvent.VK_A) {
		}
		if (keyCode == KeyEvent.VK_D) {

		}
		if (keyCode == KeyEvent.VK_S) {
		}
		
		
		if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
			exit();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
			exit();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_R) {
			exit();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
			exit();
		}
		if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
			exit();
		}
	}
	public void keyReleased(KeyEvent e) {}
	
	public void exit() {
		System.exit(0);
	}
}

record KeyEvents(int keyCode, long time) {}

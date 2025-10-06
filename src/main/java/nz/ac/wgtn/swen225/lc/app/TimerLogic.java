package nz.ac.wgtn.swen225.lc.app;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;

import nz.ac.wgtn.swen225.lc.domain.Enemy;
import nz.ac.wgtn.swen225.lc.domain.Game;

public class TimerLogic {
	private GameScreen screen;
	private LevelHandler level;
	
	public TimerLogic(GameScreen screen) {
		this.screen = screen;
		level = screen.getLevel();
	}
	
	//create the timer, ticks every 100ms, updates timer every 10 ticks
	public void startTimer() {
	    screen.setTimer(new Timer(screen.getTimer(), e -> {

			if(screen.getIsRecordedLevel()) { screen.getRp().update(); }
			
	    	if (screen.getController().getTime()) {
	    		screen.getInventoryDisplay().updateInventory(screen.getInventory(), screen.getGame());
	 
	    		screen.tick++;
	    		screen.getMazeView().updateGame(screen.getGame());
	    		screen.getMazeView().repaint();
	    		screen.setMoved(false);
	    		
	    		if (screen.tick == 2 || screen.tick == 6 ) {
    			for (Enemy enemy : screen.getGame().getEnemies()) {
    				enemy.chasePlayer(screen.getGame().getChap(), screen.getGame().getGameMaze());
    				if (enemy.getX() == screen.getGame().getChap().getX() && enemy.getY() == screen.getGame().getChap().getY()) {
    					int choice = JOptionPane.showConfirmDialog(
    						    null,
    						    "Return to Menu?",
    						    "You Died",
    						    JOptionPane.YES_NO_OPTION,
    						    JOptionPane.QUESTION_MESSAGE
    						);
    					if (choice == JOptionPane.YES_OPTION) {
    						MenuScreen m = new MenuScreen();
    						screen.dispose();
    						screen.getGameTimer().stop();
    						screen.setCurrent(0);
    					}
    					if (choice == JOptionPane.NO_OPTION) {
    						screen.getGameTimer().restart();
        					screen.setCurrent(0);
        					screen.newGame(level.changeLevel(level.getLevel()));
    					}
    				}
    			}
	    		}
    			
	    		if (screen.tick >= (1000/screen.getTimer())) { 
	    			updateTime();
	    			}
	    	}
	    })); screen.getGameTimer().start();
	}

		//update time
		public void updateTime() {
			
			if (level.game().isLevelComplete() && level.getLevel() == 2) {
				VictoryScreen s = new VictoryScreen(screen.getGame(), screen.getRecorder());
	        	screen.getGameTimer().stop();
	        	screen.dispose();
			} else if (level.game().isLevelComplete()) {
				level.setLevel(level.getLevel() + 1);
				screen.newGame(level.changeLevel(level.getLevel()));
	        	screen.getGameTimer().restart();
	        	screen.setCurrent(0);
			}
			screen.update();
	        screen.getTimerLabel().setText("Level: "+ level.getLevel() + " " +"Time: " + (60 - screen.getCurrent()) + "s");
	        
	        if (screen.getCurrent() >= 60) { 
	        	MenuScreen m = new MenuScreen(); 
	        	screen.getGameTimer().stop(); 
	        	screen.setCurrent(0);
	        	screen.dispose(); 
	        }
		}


}

package nz.ac.wgtn.swen225.lc.app;

import javax.swing.SwingUtilities;

/**
 * start the program.
 */
public class Main {

  /**
   * start a new Game.
   * @param args 
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(MenuScreen::new);
  }
}

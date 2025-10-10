package nz.ac.wgtn.swen225.lc.app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * starting screen with buttons to start, load, play recording, exit game.
 * 
 * @author Tomuri Keane, Student ID: 300662230
 */
public class MenuScreen extends JFrame {
  LevelHandler levelHandler = new LevelHandler();
  Dimension buttonSize = new Dimension(200, 50);

  /**
   * create window for the menu window contains game name, start, load,
   * loadRecording and quit buttons.
   */
  public MenuScreen() {

    setFocusable(true);
    requestFocusInWindow();

    // Generate application window
    setTitle("CHIP'S CHALLENGE");
    setSize(1000, 800);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    JPanel bgPanel = new JPanel(new BorderLayout()) {
      private Image background = new ImageIcon(
          getClass().getResource("/sprites/background.png")).getImage();

      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
      }
    };
    
    setLocationRelativeTo(null);

    // Create panel 1 column 20 px apart
    JPanel panel = new JPanel(new GridLayout(0, 1, 0, 20));
    panel.setBorder(BorderFactory.createEmptyBorder(50, 200, 50, 200));

    // Add game title to panel
    JLabel title = new JLabel("CHIP'S CHALLENGE", SwingConstants.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 36));
    title.setForeground(Color.WHITE);
    panel.add(title);

    // Add start button to panel
    JButton startBtn = createButton("Start");

    // Add load game button to panel
    JButton loadBtn = createButton("Load Game");

    // Add record button
    JButton loadRecBtn = createButton("Load Recording");

    // Add quit button
    JButton quitBtn = createButton("Quit");
    
    // when button is pressed do the buttons method
    startBtn.addActionListener(e -> startLevel());
    loadBtn.addActionListener(e -> loadGame());
    loadRecBtn.addActionListener(e -> loadRecording());
    quitBtn.addActionListener(e -> exit());

    // add the buttons to the panel
    panel.add(startBtn);
    panel.add(loadBtn);
    panel.add(loadRecBtn);
    panel.add(quitBtn);

    // Add panel to window
    panel.setOpaque(false);
    bgPanel.add(panel, BorderLayout.CENTER);
    add(bgPanel);
    setVisible(true);
  }

  /**
   * generate buttons that are more visually appealing.
   *
   * @param text is what the button says
   * @return a new button
   * 
   */
  private JButton createButton(String text) {
    JButton btn = new JButton(text);
    btn.setPreferredSize(buttonSize);
    btn.setFocusPainted(false);
    btn.setFont(new Font("Arial", Font.BOLD, 50));
    btn.setBackground(new Color(250, 250, 0));
    btn.setForeground(Color.BLACK);
    btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    return btn;
  }

  /**
   *  delete this window and start recorded level.
   */
  public void loadRecording() {
    levelHandler.startRecordedLevel();
    if (levelHandler.getData() != null) {
      this.dispose();
    }
  }

  /**
   *  delete this window and start level.
   */
  public void startLevel() {
    levelHandler.startLevel();
    this.dispose();
  }

  /**
   *  delete this window and start level.
   */
  public void loadGame() {
    levelHandler.loadGame(null);
    if (levelHandler.getData() != null) {
      this.dispose();
    }
  }

  /**
   *  quit the entire program.
   */
  public void exit() {
    LevelHandler.exit();
  }
}

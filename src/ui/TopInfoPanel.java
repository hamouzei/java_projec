package ui;

import javax.swing.*;
import java.awt.*;

public class TopInfoPanel extends JPanel {

  public JLabel albumArt = new JLabel();
  public JLabel songTitle = new JLabel("Select a song to play", SwingConstants.CENTER);

  public TopInfoPanel() {
    setLayout(new BorderLayout());
    setBackground(UITheme.BG_DARK);

    albumArt.setPreferredSize(new Dimension(180, 180));
    albumArt.setOpaque(true);
    albumArt.setBackground(Color.GRAY);

    songTitle.setForeground(UITheme.GREEN);
    songTitle.setFont(UITheme.LARGE);

    add(albumArt, BorderLayout.WEST);
    add(songTitle, BorderLayout.CENTER);
  }
}

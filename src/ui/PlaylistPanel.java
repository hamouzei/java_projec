package ui;

import model.Song;

import javax.swing.*;
import java.awt.*;

public class PlaylistPanel extends JPanel {

  public DefaultListModel<Song> model = new DefaultListModel<>();
  public JList<Song> list = new JList<>(model);

  public PlaylistPanel() {
    setLayout(new BorderLayout());
    setBackground(UITheme.BG_PANEL);

    list.setBackground(UITheme.BG_DARK);
    list.setForeground(UITheme.TEXT);
    list.setSelectionBackground(UITheme.GREEN);
    list.setFont(UITheme.NORMAL);

    add(new JScrollPane(list), BorderLayout.CENTER);
  }
}

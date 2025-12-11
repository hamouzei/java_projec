package ui;

import javax.swing.*;
import java.awt.*;

public class PlayerControlsPanel extends JPanel {

  public JButton play = new JButton("Play");
  public JButton pause = new JButton("Pause");
  public JButton stop = new JButton("Stop");
  public JButton next = new JButton("Next");
  public JButton prev = new JButton("Prev");
  public JButton shuffle = new JButton("Shuffle");
  public JButton repeat = new JButton("Repeat");

  public JSlider progress = new JSlider();

  public PlayerControlsPanel() {
    setLayout(new BorderLayout());
    setBackground(UITheme.BG_PANEL);

    // Style
    style(play);
    style(pause);
    style(stop);
    style(next);
    style(prev);
    style(shuffle);
    style(repeat);

    JPanel buttons = new JPanel(new FlowLayout());
    buttons.setBackground(UITheme.BG_PANEL);

    buttons.add(prev);
    buttons.add(play);
    buttons.add(pause);
    buttons.add(stop);
    buttons.add(next);
    buttons.add(shuffle);
    buttons.add(repeat);

    progress.setBackground(UITheme.BG_PANEL);

    add(progress, BorderLayout.NORTH);
    add(buttons, BorderLayout.SOUTH);
  }

  private void style(JButton btn) {
    btn.setBackground(UITheme.GREEN);
    btn.setForeground(Color.BLACK);
    btn.setFocusPainted(false);
  }
}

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

  public JSlider progress = new JSlider(0, 100, 0);
  public JLabel currentTimeLabel = new JLabel("0:00");
  public JLabel totalTimeLabel = new JLabel("0:00");

  public PlayerControlsPanel() {
    setLayout(new BorderLayout());
    setBackground(UITheme.BG_PANEL);

    // Configure progress bar
    progress.setBackground(UITheme.BG_PANEL);
    progress.setValue(0);
    progress.setEnabled(false); // Disable initially until a song is loaded

    // Configure time labels
    currentTimeLabel.setForeground(UITheme.TEXT);
    currentTimeLabel.setFont(UITheme.NORMAL);
    totalTimeLabel.setForeground(UITheme.TEXT);
    totalTimeLabel.setFont(UITheme.NORMAL);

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

    // Create a panel for the progress bar with time labels
    JPanel progressPanel = new JPanel(new BorderLayout());
    progressPanel.setBackground(UITheme.BG_PANEL);

    // Create a panel for the time labels
    JPanel timeLabelsPanel = new JPanel(new BorderLayout());
    timeLabelsPanel.setBackground(UITheme.BG_PANEL);
    timeLabelsPanel.add(currentTimeLabel, BorderLayout.WEST);
    timeLabelsPanel.add(totalTimeLabel, BorderLayout.EAST);

    // Add the time labels and progress bar to the progress panel
    progressPanel.add(timeLabelsPanel, BorderLayout.NORTH);
    progressPanel.add(progress, BorderLayout.CENTER);

    // Add padding around the progress section
    progressPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

    add(progressPanel, BorderLayout.NORTH);
    add(buttons, BorderLayout.SOUTH);
  }

  private void style(JButton btn) {
    btn.setBackground(UITheme.GREEN);
    btn.setForeground(Color.BLACK);
    btn.setFocusPainted(false);
  }

  // Method to update the progress bar value
  public void updateProgress(int value) {
    SwingUtilities.invokeLater(() -> {
      progress.setValue(value);
    });
  }

  // Method to enable/disable the progress bar
  public void setProgressEnabled(boolean enabled) {
    SwingUtilities.invokeLater(() -> {
      progress.setEnabled(enabled);
    });
  }

  // Method to update the current time display
  public void updateCurrentTime(String time) {
    SwingUtilities.invokeLater(() -> {
      currentTimeLabel.setText(time);
    });
  }

  // Method to update the total time display
  public void updateTotalTime(String time) {
    SwingUtilities.invokeLater(() -> {
      totalTimeLabel.setText(time);
    });
  }
}

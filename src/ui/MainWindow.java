package ui;

import model.Song;
import player.AudioPlayer;
import player.PlaylistManager;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MainWindow extends JFrame {

  private final TopInfoPanel top = new TopInfoPanel();
  private final PlaylistPanel playlistPanel = new PlaylistPanel();
  private final PlayerControlsPanel controls = new PlayerControlsPanel();

  private final AudioPlayer audio = new AudioPlayer();
  private final PlaylistManager playlist = new PlaylistManager();

  public MainWindow() {
    super("Dark Music Player");

    setLayout(new BorderLayout());
    setSize(850, 600);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    add(top, BorderLayout.NORTH);
    add(playlistPanel, BorderLayout.CENTER);
    add(controls, BorderLayout.SOUTH);

    setupEvents();
  }

  private void setupEvents() {

    // Add songs by double-clicking the empty list background
    playlistPanel.list.addMouseListener(new java.awt.event.MouseAdapter() {
      public void mouseClicked(java.awt.event.MouseEvent evt) {
        if (evt.getClickCount() == 2 && !playlist.getPlaylist().isEmpty()) {
          playlist.setIndex(playlistPanel.list.getSelectedIndex());
          playSong();
        }
      }
    });

    controls.play.addActionListener(e -> playSong());
    controls.pause.addActionListener(e -> audio.pause());
    controls.stop.addActionListener(e -> audio.stop());

    controls.next.addActionListener(e -> {
      playlist.next();
      playSong();
    });

    controls.prev.addActionListener(e -> {
      playlist.previous();
      playSong();
    });

    controls.shuffle.addActionListener(e -> {
      playlist.shuffle = !playlist.shuffle;
      controls.shuffle.setBackground(playlist.shuffle ? Color.GREEN : UITheme.GREEN);
    });

    controls.repeat.addActionListener(e -> {
      playlist.repeat = !playlist.repeat;
      controls.repeat.setBackground(playlist.repeat ? Color.GREEN : UITheme.GREEN);
    });
  }

  private void playSong() {
    try {
      Song s = playlist.getCurrent();
      top.songTitle.setText(s.getTitle());

      AudioInputStream stream = AudioSystem.getAudioInputStream(s.getFile());
      audio.play(stream);

    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
  }

  public void addSongFiles(File[] files) {
    for (File f : files) {
      Song s = new Song(f);
      playlist.addSong(s);
      playlistPanel.model.addElement(s);
    }
  }
}

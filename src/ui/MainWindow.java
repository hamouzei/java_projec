package ui;

import model.Song;
import player.AudioPlayer;
import player.PlaylistManager;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

public class MainWindow extends JFrame {

  private final TopInfoPanel top = new TopInfoPanel();
  private final PlaylistPanel playlistPanel = new PlaylistPanel();
  private final PlayerControlsPanel controls = new PlayerControlsPanel();

  private final AudioPlayer audio = new AudioPlayer();
  private final PlaylistManager playlist = new PlaylistManager();

  private Timer progressTimer;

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

    // Handle single click to select song in playlist, double click to play
    playlistPanel.list.addMouseListener(new java.awt.event.MouseAdapter() {
      public void mouseClicked(java.awt.event.MouseEvent evt) {
        if (evt.getClickCount() == 1 && !playlist.getPlaylist().isEmpty()) {
          // Update the playlist manager to point to the selected song
          playlist.setIndex(playlistPanel.list.getSelectedIndex());
        } else if (evt.getClickCount() == 2 && !playlist.getPlaylist().isEmpty()) {
          // Double click plays the selected song
          playlist.setIndex(playlistPanel.list.getSelectedIndex());
          playSelectedSong();
        }
      }
    });

    // Play button now acts as play/resume if audio was paused, or plays selected song if none playing
    controls.play.addActionListener(e -> {
      if (audio.isPlaying()) {
        audio.pause();
        stopProgressTimer();
      } else if (audio.getClip() != null && !audio.getClip().isActive()) {
        // Audio was paused, so resume
        audio.resume();
        startProgressTimer();
      } else {
        // No audio is currently loaded, play the selected song
        playSelectedSong();
      }
    });

    controls.pause.addActionListener(e -> {
      audio.pause();
      stopProgressTimer();
    });

    controls.stop.addActionListener(e -> {
      audio.stop();
      stopProgressTimer();
      controls.updateProgress(0); // Reset progress bar when stopped
      controls.updateCurrentTime("0:00"); // Reset current time when stopped
    });

    controls.next.addActionListener(e -> {
      playlist.next();
      playSelectedSong();
    });

    controls.prev.addActionListener(e -> {
      playlist.previous();
      playSelectedSong();
    });

    controls.shuffle.addActionListener(e -> {
      playlist.shuffle = !playlist.shuffle;
      controls.shuffle.setBackground(playlist.shuffle ? Color.GREEN : UITheme.GREEN);
    });

    controls.repeat.addActionListener(e -> {
      playlist.repeat = !playlist.repeat;
      controls.repeat.setBackground(playlist.repeat ? Color.GREEN : UITheme.GREEN);
    });

    // Add mouse listener to progress bar for seeking
    controls.progress.addMouseListener(new java.awt.event.MouseAdapter() {
      @Override
      public void mousePressed(java.awt.event.MouseEvent e) {
        if (audio.getTotalDuration() > 0) {
          int clickX = e.getX();
          int sliderWidth = controls.progress.getWidth();
          int percentage = Math.min(100, Math.max(0, (clickX * 100) / sliderWidth));

          audio.seekToPosition(percentage);
          controls.updateProgress(percentage);

          // Update time display after seeking
          long currentPositionMs = (audio.getTotalDuration() * percentage) / 100;
          controls.updateCurrentTime(formatTime(currentPositionMs));
        }
      }
    });
  }

  // Method to play the currently selected song
  private void playSelectedSong() {
    try {
      Song s = playlist.getCurrent();
      top.songTitle.setText(s.getTitle());

      // Set the artwork for the current song
      setArtworkForCurrentSong(s);

      AudioInputStream stream = AudioSystem.getAudioInputStream(s.getFile());
      audio.play(stream);

      // Update total time display and enable the progress bar and start timer
      controls.updateTotalTime(formatTime(audio.getTotalDuration()));
      controls.setProgressEnabled(true);
      startProgressTimer();

    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
  }

  private void setArtworkForCurrentSong(Song song) {
    File artworkFile = song.getArtworkFile();
    if (artworkFile != null && artworkFile.exists()) {
      try {
        ImageIcon icon = new ImageIcon(artworkFile.getAbsolutePath());
        // Scale the image to fit the album art display area
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(top.albumArt.getWidth(), top.albumArt.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(newImg);
        top.albumArt.setIcon(scaledIcon);
        // Clear any text when showing artwork
        top.albumArt.setText("");
      } catch (Exception e) {
        System.out.println("Error loading artwork: " + e.getMessage());
        // If there's an error loading the artwork, use a default icon
        top.albumArt.setIcon(null);
        top.albumArt.setText("ARTWORK");
        top.albumArt.setHorizontalTextPosition(SwingConstants.CENTER);
        top.albumArt.setVerticalTextPosition(SwingConstants.CENTER);
      }
    } else {
      // If no artwork is found, clear the icon and show default text
      top.albumArt.setIcon(null);
      top.albumArt.setText("NO ARTWORK");
      top.albumArt.setHorizontalTextPosition(SwingConstants.CENTER);
      top.albumArt.setVerticalTextPosition(SwingConstants.CENTER);
    }
  }

  private void playSong() {
    // Check if a song is selected, if not and playlist is not empty, select the first song
    if (playlist.getPlaylist().size() > 0 && playlistPanel.list.getSelectedIndex() == -1) {
      playlistPanel.list.setSelectedIndex(0);
      playlist.setIndex(0);
    }

    try {
      Song s = playlist.getCurrent();
      top.songTitle.setText(s.getTitle());

      // Set the artwork for the current song
      setArtworkForCurrentSong(s);

      AudioInputStream stream = AudioSystem.getAudioInputStream(s.getFile());
      audio.play(stream);

      // Update total time display and enable the progress bar and start timer
      controls.updateTotalTime(formatTime(audio.getTotalDuration()));
      controls.setProgressEnabled(true);
      startProgressTimer();

    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
  }

  public void addSongFiles(File[] files) {
    int initialSize = playlist.getPlaylist().size();

    for (File f : files) {
      Song s = new Song(f);
      playlist.addSong(s);
      playlistPanel.model.addElement(s);
    }

    // If the playlist was empty before adding these songs, select the first one
    if (initialSize == 0 && playlist.getPlaylist().size() > 0) {
      playlistPanel.list.setSelectedIndex(0);
      playlist.setIndex(0);
    }
  }

  private void startProgressTimer() {
    stopProgressTimer(); // Stop any existing timer

    progressTimer = new Timer("ProgressBarTimer", true);
    progressTimer.scheduleAtFixedRate(new TimerTask() {
      @Override
      public void run() {
        if (audio.isPlaying()) {
          int progress = audio.getProgressPercentage();
          long currentPosition = audio.getCurrentPosition();
          controls.updateProgress(progress);
          controls.updateCurrentTime(formatTime(currentPosition));

          // Check if song has completed playing (reached the end)
          if (currentPosition >= audio.getTotalDuration() - 1000) { // Allow 1 second tolerance
            SwingUtilities.invokeLater(() -> {
              if (playlist.repeat) {
                // If repeat is enabled, play the same song again
                playSelectedSong();
              } else {
                // If not repeating, move to next song
                SwingUtilities.invokeLater(() -> {
                  playlist.next();
                  playSelectedSong();
                });
              }
            });
          }
        } else {
          // If not playing but audio is still loaded, get position from paused position
          int progress = audio.getProgressPercentage();
          long currentPosition = audio.getCurrentPosition();
          controls.updateProgress(progress);
          controls.updateCurrentTime(formatTime(currentPosition));
        }
      }
    }, 0, 200); // Update every 200ms
  }

  private void stopProgressTimer() {
    if (progressTimer != null) {
      progressTimer.cancel();
      progressTimer = null;
    }
  }

  // Helper method to format time in MM:SS format
  private String formatTime(long milliseconds) {
    long totalSeconds = milliseconds / 1000;
    long minutes = totalSeconds / 60;
    long seconds = totalSeconds % 60;
    return minutes + ":" + String.format("%02d", seconds);
  }
}

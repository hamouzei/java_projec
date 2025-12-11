package player;

import javax.sound.sampled.*;
import java.util.Timer;
import java.util.TimerTask;

public class AudioPlayer {
  private Clip clip;
  private long pausedPosition = 0;
  private long totalDuration = 0;
  private Timer timer;
  private volatile boolean isPlaying = false;

  public void play(AudioInputStream stream) throws Exception {
    stop(); // Stop any currently playing audio
    clip = AudioSystem.getClip();
    clip.open(stream);

    // Get the total duration of the audio
    AudioFormat format = clip.getFormat();
    long frames = clip.getFrameLength();
    totalDuration = (long) ((frames / format.getFrameRate()) * 1000); // Convert to milliseconds

    clip.start();
    isPlaying = true;

    // Start timer to update progress periodically
    startProgressTimer();
  }

  public void pause() {
    if (clip != null && clip.isActive()) {
      pausedPosition = clip.getMicrosecondPosition();
      clip.stop();
      isPlaying = false;
      stopProgressTimer();
    }
  }

  public void resume() {
    if (clip != null && !isPlaying) {
      clip.setMicrosecondPosition(pausedPosition);
      clip.start();
      isPlaying = true;

      // Restart timer to update progress
      startProgressTimer();
    }
  }

  public void stop() {
    if (clip != null) {
      clip.stop();
      clip.close();
      pausedPosition = 0;
      isPlaying = false;
      stopProgressTimer();
    }
  }

  public Clip getClip() {
    return clip;
  }

  public long getCurrentPosition() {
    if (clip != null) {
      if (isPlaying) {
        return clip.getMicrosecondPosition() / 1000; // Convert microseconds to milliseconds
      } else {
        return pausedPosition / 1000; // Convert microseconds to milliseconds
      }
    }
    return 0;
  }

  public long getTotalDuration() {
    return totalDuration;
  }

  public int getProgressPercentage() {
    if (totalDuration > 0) {
      long currentPosition = getCurrentPosition();
      return (int) ((currentPosition * 100) / totalDuration);
    }
    return 0;
  }

  public void seekToPosition(int percentage) {
    if (clip != null && totalDuration > 0) {
      long newPosition = (totalDuration * percentage) / 100;
      clip.setMicrosecondPosition(newPosition * 1000); // Convert milliseconds to microseconds

      // Resume if was playing before seeking
      if (isPlaying) {
        clip.start();
      }
    }
  }

  private void startProgressTimer() {
    stopProgressTimer(); // Stop any existing timer

    timer = new Timer("ProgressTimer", true);
    timer.scheduleAtFixedRate(new TimerTask() {
      @Override
      public void run() {
        // Timer updates will be handled externally by the UI
      }
    }, 0, 100); // Update every 100ms
  }

  private void stopProgressTimer() {
    if (timer != null) {
      timer.cancel();
      timer = null;
    }
  }

  public boolean isPlaying() {
    return isPlaying;
  }
}

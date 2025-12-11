package player;

import javax.sound.sampled.*;

public class AudioPlayer {
  private Clip clip;
  private long pausedPosition = 0;

  public void play(AudioInputStream stream) throws Exception {
    stop();
    clip = AudioSystem.getClip();
    clip.open(stream);
    clip.start();
  }

  public void pause() {
    if (clip != null && clip.isActive()) {
      pausedPosition = clip.getMicrosecondPosition();
      clip.stop();
    }
  }

  public void resume() {
    if (clip != null) {
      clip.setMicrosecondPosition(pausedPosition);
      clip.start();
    }
  }

  public void stop() {
    if (clip != null) {
      clip.stop();
      clip.close();
      pausedPosition = 0;
    }
  }

  public Clip getClip() {
    return clip;
  }
}

package player;

import model.Song;
import java.util.ArrayList;
import java.util.Random;

public class PlaylistManager {
  private final ArrayList<Song> playlist = new ArrayList<>();
  private int currentIndex = 0;
  public boolean shuffle = false;
  public boolean repeat = false;

  public void addSong(Song song) {
    playlist.add(song);
  }

  public ArrayList<Song> getPlaylist() {
    return playlist;
  }

  public Song getCurrent() {
    return playlist.get(currentIndex);
  }

  public Song next() {
    if (shuffle) {
      // If shuffle is enabled, pick a random song
      currentIndex = new Random().nextInt(playlist.size());
    } else {
      // If shuffle is not enabled, move to next song in sequence
      currentIndex = (currentIndex + 1) % playlist.size();
    }
    return getCurrent();
  }

  public Song previous() {
    if (shuffle) {
      // If shuffle is enabled, pick a random song
      currentIndex = new Random().nextInt(playlist.size());
    } else {
      // If shuffle is not enabled, move to previous song in sequence
      currentIndex = (currentIndex == 0) ? playlist.size() - 1 : currentIndex - 1;
    }
    return getCurrent();
  }

  public void setIndex(int i) {
    currentIndex = i;
  }
}

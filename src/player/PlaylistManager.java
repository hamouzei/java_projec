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
    if (!repeat) {
      currentIndex = shuffle ? new Random().nextInt(playlist.size()) : (currentIndex + 1) % playlist.size();
    }
    return getCurrent();
  }

  public Song previous() {
    currentIndex = (currentIndex == 0) ? playlist.size() - 1 : currentIndex - 1;
    return getCurrent();
  }

  public void setIndex(int i) {
    currentIndex = i;
  }
}

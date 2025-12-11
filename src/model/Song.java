package model;

import java.io.File;

public class Song {
  private final File file;
  private File artworkFile;
  private Boolean artworkFound = null; // Cache whether artwork was found or not

  public Song(File file) {
    this.file = file;
  }

  public File getFile() {
    return file;
  }

  public File getArtworkFile() {
    if (artworkFound == null) {
      artworkFile = findArtworkFile();
      artworkFound = (artworkFile != null);
    }
    return artworkFile;
  }

  private File findArtworkFile() {
    // First, look for artwork by the same name in the @artwork folder
    String songBaseName = getBaseName(file.getName());

    // Look in the main @artwork folder at the project root (one level up from music folder)
    File projectRoot = file.getParentFile().getParentFile(); // Go up from music/ to project root
    File artworkDir = new File(projectRoot, "@artwork");

    if (artworkDir != null && artworkDir.exists() && artworkDir.isDirectory()) {
      String[] imageExtensions = {".jpg", ".png", ".jpeg", ".gif", ".bmp"};

      for (String ext : imageExtensions) {
        File artwork = new File(artworkDir, songBaseName + ext);
        if (artwork.exists()) {
          return artwork;
        }
      }

      // If no exact match, look for common generic names in @artwork folder
      String[] genericNames = {"cover.jpg", "cover.png", "album.jpg", "album.png",
                               "folder.jpg", "folder.png", songBaseName + ".jpg",
                               songBaseName + ".png"};

      for (String name : genericNames) {
        File artwork = new File(artworkDir, name);
        if (artwork.exists()) {
          return artwork;
        }
      }
    }

    // If no artwork found in @artwork folder, return null
    return null;
  }

  private String getBaseName(String fileName) {
    int lastDotIndex = fileName.lastIndexOf('.');
    return (lastDotIndex > 0) ? fileName.substring(0, lastDotIndex) : fileName;
  }

  public String getTitle() {
    return file.getName();
  }

  @Override
  public String toString() {
    return getTitle();
  }
}

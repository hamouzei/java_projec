import ui.MainWindow;

import javax.swing.*;
import java.io.File;

public class App {
  public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
      MainWindow window = new MainWindow();
      window.setVisible(true);

      // Example: Auto-load folder
      File music = new File("music/");
      if (music.exists()) {
        window.addSongFiles(music.listFiles());
      }
    });
  }
}

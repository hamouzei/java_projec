# Java Music Player Project

## Project Overview

This is a Java-based desktop music player application with a dark-themed user interface. The application allows users to play audio files, manage playlists, and control playback with standard media controls. The project follows a modular architecture with separate packages for the model, player logic, and user interface components.

### Architecture

The project is organized into three main packages:

1. **Model (`model`)**: Contains the `Song` class representing individual audio tracks
2. **Player (`player`)**: Manages audio playback and playlist functionality
   - `AudioPlayer`: Handles actual audio playback using Java's Sound API
   - `PlaylistManager`: Manages the playlist and tracks current position
3. **UI (`ui`)**: Implements the user interface components
   - `MainWindow`: Main application window
   - `TopInfoPanel`: Displays current song information
   - `PlaylistPanel`: Shows the list of available songs
   - `PlayerControlsPanel`: Contains playback control buttons
   - `UITheme`: Defines color scheme and fonts for the dark theme

### Features

- Dark-themed user interface
- Basic playback controls (play, pause, stop)
- Navigation controls (next, previous)
- Playlist management
- Shuffle and repeat modes
- Automatic loading of music files from a "music/" directory

### Building and Running

#### Prerequisites
- Java Development Kit (JDK) 8 or later

#### Running the Application
The application can be compiled and run using standard Java tools:

1. Compile all source files:
   ```bash
   javac -d bin src/App.java src/model/*.java src/player/*.java src/ui/*.java
   ```

2. Run the application:
   ```bash
   java -cp bin App
   ```

Alternatively, if using an IDE like IntelliJ IDEA or Eclipse, you can import the project and run the `App.java` file as the main class.

Place music files in a `music/` directory in the project root to have them automatically loaded when the application starts.

### Development Conventions

- The code follows standard Java naming conventions
- The UI uses a custom dark theme defined in `UITheme.java`
- Event handling is implemented using anonymous inner classes
- The project uses Java Swing for GUI components
- Error handling is done with try-catch blocks and JOptionPane for user notifications

### Key Components

- **App.java**: Entry point of the application
- **MainWindow.java**: Main window that orchestrates all UI components and connects them with player functionality
- **AudioPlayer.java**: Handles the actual audio playback using Java's javax.sound.sampled package
- **PlaylistManager.java**: Manages the playlist and handles navigation logic
- **Song.java**: Simple data class representing a music track

### File Structure

```
D:\java_projec\
├───QWEN.md
├───music\                    # Music files directory (auto-loaded)
│   └───chweki.wav
└───src\
    ├───App.java              # Application entry point
    ├───model\
    │   └───Song.java         # Song data model
    ├───player\
    │   ├───AudioPlayer.java  # Audio playback logic
    │   └───PlaylistManager.java # Playlist management
    └───ui\
        ├───MainWindow.java   # Main application window
        ├───PlayerControlsPanel.java # Playback controls
        ├───PlaylistPanel.java # Playlist display
        ├───TopInfoPanel.java # Current song info display
        └───UITheme.java      # UI styling constants
```

### Known Limitations

- No progress bar implemented for tracking song position
- Album art display is not functional, defaults to gray background
- Limited audio format support depending on Java's AudioSystem capabilities
- No volume control
- Music files are auto-loaded but there's no manual file browser
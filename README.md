# Music Analyzer & Player 🎵

A Java-based music player and analyzer that identifies instruments, detects pitch, and displays musical notes.

## Features

- ✅ Play audio files (MP3/WAV)
- ✅ Real-time pitch detection
- ✅ Musical note identification
- ✅ Instrument detection
- ✅ Audio waveform visualization
- ✅ Modern JavaFX UI

## Technologies Used

- **Language**: Java 11+
- **GUI**: JavaFX
- **Audio Processing**: TarsosDSP
- **Build Tool**: Maven

## Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Installation

```bash
# Clone the repository
git clone https://github.com/rohit-2025/Music-Analyzer-play.git
cd Music-Analyzer-play

# Build the project
mvn clean install

# Run the application
mvn javafx:run
```

## Project Structure

```
src/main/java/com/musicanalyzer/
├── MusicAnalyzerApp.java          # Main entry point
├── audio/
│   ├── AudioPlayer.java           # Audio playback
│   ├── AudioAnalyzer.java         # Pitch detection
│   └── InstrumentDetector.java    # Instrument identification
└── ui/
    ├── MainWindow.java            # Main UI window
    ├── PlayerPanel.java           # Player controls
    └── AnalyzerPanel.java         # Analysis display
```

## Usage

1. Open the application
2. Click "File" → "Open Audio File" to select an MP3 or WAV file
3. Press ▶ to play
4. View detected notes and instruments in real-time

## Future Enhancements

- [ ] Waveform visualization
- [ ] Sheet music display
- [ ] Audio recording capability
- [ ] Effects support (reverb, EQ, etc.)
- [ ] Playlist management
- [ ] Song lyrics display

## License

MIT License - feel free to use and modify!

## Author

**Rohit Sharma** - [GitHub](https://github.com/rohit-2025)

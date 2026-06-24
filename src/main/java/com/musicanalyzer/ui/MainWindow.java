package com.musicanalyzer.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import com.musicanalyzer.audio.AudioPlayer;
import com.musicanalyzer.audio.AudioAnalyzer;
import com.musicanalyzer.audio.InstrumentDetector;

import java.io.File;

public class MainWindow {
    private Stage stage;
    private AudioPlayer audioPlayer;
    private AudioAnalyzer audioAnalyzer;
    private InstrumentDetector instrumentDetector;
    private PlayerPanel playerPanel;
    private AnalyzerPanel analyzerPanel;

    public MainWindow(Stage stage) {
        this.stage = stage;
        this.audioPlayer = new AudioPlayer();
        this.audioAnalyzer = new AudioAnalyzer();
        this.instrumentDetector = new InstrumentDetector();
    }

    public void show() {
        stage.setTitle("Music Analyzer & Player");
        stage.setWidth(1200);
        stage.setHeight(700);

        BorderPane root = new BorderPane();
        
        // Top menu bar
        MenuBar menuBar = createMenuBar();
        root.setTop(menuBar);
        
        // Left panel - Player
        playerPanel = new PlayerPanel(audioPlayer, this::onFileLoaded);
        
        // Right panel - Analyzer
        analyzerPanel = new AnalyzerPanel(audioAnalyzer, instrumentDetector);
        
        // Main content
        HBox mainContent = new HBox(10);
        mainContent.setPadding(new Insets(10));
        mainContent.getChildren().addAll(
            playerPanel.getPanel(),
            new Separator(javafx.geometry.Orientation.VERTICAL),
            analyzerPanel.getPanel()
        );
        HBox.setHgrow(playerPanel.getPanel(), javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(analyzerPanel.getPanel(), javafx.scene.layout.Priority.ALWAYS);
        
        root.setCenter(mainContent);
        
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();
        
        Menu fileMenu = new Menu("File");
        MenuItem openItem = new MenuItem("Open Audio File");
        openItem.setOnAction(e -> openAudioFile());
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> stage.close());
        fileMenu.getItems().addAll(openItem, new SeparatorMenuItem(), exitItem);
        
        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAbout());
        helpMenu.getItems().add(aboutItem);
        
        menuBar.getMenus().addAll(fileMenu, helpMenu);
        return menuBar;
    }

    private void openAudioFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Audio File");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Audio Files", "*.mp3", "*.wav"),
            new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            audioPlayer.loadAudio(file.getAbsolutePath());
            playerPanel.updateFileInfo(file);
            onFileLoaded(file.getAbsolutePath());
        }
    }

    private void onFileLoaded(String filePath) {
        try {
            audioAnalyzer.analyzePitch(filePath);
            instrumentDetector.detectInstruments(audioAnalyzer.getDetectedNotes());
            analyzerPanel.updateNotes(audioAnalyzer.getDetectedNotes());
            analyzerPanel.updateInstruments(instrumentDetector.getDetectedInstruments());
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Analysis Error");
            alert.setContentText("Error analyzing audio: " + e.getMessage());
            alert.showAndWait();
        }
    }

    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About Music Analyzer & Player");
        alert.setHeaderText("Music Analyzer & Player v1.0");
        alert.setContentText("A Java application to play and analyze music files.\n" +
                           "Detects instruments, pitch, and displays musical notes.");
        alert.showAndWait();
    }
}
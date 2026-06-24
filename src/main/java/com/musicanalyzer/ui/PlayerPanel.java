package com.musicanalyzer.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.animation.AnimationTimer;
import com.musicanalyzer.audio.AudioPlayer;
import java.io.File;

public class PlayerPanel {
    private AudioPlayer audioPlayer;
    private VBox panel;
    private Label fileNameLabel;
    private Label durationLabel;
    private Label currentTimeLabel;
    private Slider progressSlider;
    private Button playButton;
    private Button pauseButton;
    private Button stopButton;
    private Callback onFileLoaded;
    private AnimationTimer timer;

    @FunctionalInterface
    public interface Callback {
        void onFileLoaded(String filePath);
    }

    public PlayerPanel(AudioPlayer audioPlayer, Callback onFileLoaded) {
        this.audioPlayer = audioPlayer;
        this.onFileLoaded = onFileLoaded;
        createUI();
        startTimer();
    }

    private void createUI() {
        panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 5;");

        // File info section
        VBox infoBox = new VBox(5);
        fileNameLabel = new Label("No file loaded");
        fileNameLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        durationLabel = new Label("Duration: --:--");
        infoBox.getChildren().addAll(fileNameLabel, durationLabel);

        // Progress section
        progressSlider = new Slider(0, 100, 0);
        progressSlider.setStyle("-fx-padding: 5;");
        progressSlider.setOnMouseReleased(e -> {
            if (audioPlayer.getMediaPlayer() != null) {
                audioPlayer.seek(progressSlider.getValue());
            }
        });

        currentTimeLabel = new Label("00:00");
        HBox progressBox = new HBox(5);
        progressBox.getChildren().addAll(currentTimeLabel, progressSlider);
        HBox.setHgrow(progressSlider, javafx.scene.layout.Priority.ALWAYS);

        // Control buttons
        playButton = new Button("▶");
        playButton.setPrefWidth(50);
        playButton.setOnAction(e -> audioPlayer.play());

        pauseButton = new Button("⏸");
        pauseButton.setPrefWidth(50);
        pauseButton.setOnAction(e -> audioPlayer.pause());

        stopButton = new Button("⏹");
        stopButton.setPrefWidth(50);
        stopButton.setOnAction(e -> audioPlayer.stop());

        HBox controlBox = new HBox(10);
        controlBox.getChildren().addAll(playButton, pauseButton, stopButton);

        panel.getChildren().addAll(infoBox, progressBox, controlBox);
    }

    private void startTimer() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (audioPlayer.getMediaPlayer() != null) {
                    double current = audioPlayer.getCurrentTime();
                    double total = audioPlayer.getTotalDuration();
                    
                    currentTimeLabel.setText(formatTime(current));
                    
                    if (total > 0) {
                        progressSlider.setMax(total);
                        if (!progressSlider.isPressed()) {
                            progressSlider.setValue(current);
                        }
                    }
                }
            }
        };
        timer.start();
    }

    private String formatTime(double seconds) {
        int mins = (int) seconds / 60;
        int secs = (int) seconds % 60;
        return String.format("%02d:%02d", mins, secs);
    }

    public void updateFileInfo(File file) {
        fileNameLabel.setText("♪ " + file.getName());
        // Duration will update via timer
    }

    public VBox getPanel() {
        return panel;
    }
}
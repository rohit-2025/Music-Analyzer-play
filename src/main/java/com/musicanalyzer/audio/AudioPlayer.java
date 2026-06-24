package com.musicanalyzer.audio;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class AudioPlayer {
    private MediaPlayer mediaPlayer;
    private String currentFile;

    public void loadAudio(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new IllegalArgumentException("File not found: " + filePath);
            }
            
            String uri = file.toURI().toString();
            Media media = new Media(uri);
            
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            
            mediaPlayer = new MediaPlayer(media);
            currentFile = filePath;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void play() {
        if (mediaPlayer != null) {
            mediaPlayer.play();
        }
    }

    public void pause() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public void seek(double seconds) {
        if (mediaPlayer != null) {
            mediaPlayer.seek(javafx.util.Duration.seconds(seconds));
        }
    }

    public double getCurrentTime() {
        return mediaPlayer != null ? mediaPlayer.getCurrentTime().toSeconds() : 0;
    }

    public double getTotalDuration() {
        return mediaPlayer != null ? mediaPlayer.getTotalDuration().toSeconds() : 0;
    }

    public MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }

    public String getCurrentFile() {
        return currentFile;
    }
}
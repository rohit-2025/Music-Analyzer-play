package com.musicanalyzer;

import javafx.application.Application;
import javafx.stage.Stage;
import com.musicanalyzer.ui.MainWindow;

public class MusicAnalyzerApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        MainWindow mainWindow = new MainWindow(primaryStage);
        mainWindow.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
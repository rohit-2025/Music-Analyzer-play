package com.musicanalyzer.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import com.musicanalyzer.audio.AudioAnalyzer;
import com.musicanalyzer.audio.InstrumentDetector;
import java.util.List;
import java.util.Set;

public class AnalyzerPanel {
    private AudioAnalyzer audioAnalyzer;
    private InstrumentDetector instrumentDetector;
    private VBox panel;
    private TableView<NoteRow> notesTable;
    private ListView<String> instrumentsList;

    public AnalyzerPanel(AudioAnalyzer audioAnalyzer, InstrumentDetector instrumentDetector) {
        this.audioAnalyzer = audioAnalyzer;
        this.instrumentDetector = instrumentDetector;
        createUI();
    }

    private void createUI() {
        panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 5;");

        // Title
        Label titleLabel = new Label("Analysis Results");
        titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        // Detected Instruments
        Label instrumentsLabel = new Label("Detected Instruments:");
        instrumentsList = new ListView<>();
        instrumentsList.setPrefHeight(100);

        // Detected Notes Table
        Label notesLabel = new Label("Detected Notes (Pitch):");
        notesTable = new TableView<>();
        notesTable.setPrefHeight(250);
        setupNotesTable();

        panel.getChildren().addAll(
            titleLabel,
            new Separator(),
            instrumentsLabel,
            instrumentsList,
            new Separator(),
            notesLabel,
            notesTable
        );
    }

    private void setupNotesTable() {
        TableColumn<NoteRow, String> timeCol = new TableColumn<>("Time (s)");
        timeCol.setCellValueFactory(cellData -> javafx.beans.binding.Bindings.createStringBinding(
            () -> String.format("%.2f", cellData.getValue().time)));

        TableColumn<NoteRow, String> noteCol = new TableColumn<>("Note");
        noteCol.setCellValueFactory(cellData -> javafx.beans.binding.Bindings.createStringBinding(
            () -> cellData.getValue().noteName));

        TableColumn<NoteRow, String> octaveCol = new TableColumn<>("Octave");
        octaveCol.setCellValueFactory(cellData -> javafx.beans.binding.Bindings.createStringBinding(
            () -> String.valueOf(cellData.getValue().octave)));

        TableColumn<NoteRow, String> freqCol = new TableColumn<>("Frequency (Hz)");
        freqCol.setCellValueFactory(cellData -> javafx.beans.binding.Bindings.createStringBinding(
            () -> String.format("%.2f", cellData.getValue().frequency)));

        notesTable.getColumns().addAll(timeCol, noteCol, octaveCol, freqCol);
    }

    public void updateNotes(List<AudioAnalyzer.Note> notes) {
        javafx.collections.ObservableList<NoteRow> rows = javafx.collections.FXCollections.observableArrayList();
        for (AudioAnalyzer.Note note : notes) {
            rows.add(new NoteRow(note.time, note.noteName, note.octave, note.frequency));
        }
        notesTable.setItems(rows);
    }

    public void updateInstruments(Set<String> instruments) {
        javafx.collections.ObservableList<String> items = javafx.collections.FXCollections.observableArrayList(instruments);
        instrumentsList.setItems(items);
    }

    public VBox getPanel() {
        return panel;
    }

    public static class NoteRow {
        public double time;
        public String noteName;
        public int octave;
        public float frequency;

        public NoteRow(double time, String noteName, int octave, float frequency) {
            this.time = time;
            this.noteName = noteName;
            this.octave = octave;
            this.frequency = frequency;
        }
    }
}
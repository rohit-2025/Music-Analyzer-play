package com.musicanalyzer.audio;

import be.tarsos.dsp.AudioDispatcher;
import be.tarsos.dsp.AudioEvent;
import be.tarsos.dsp.AudioProcessor;
import be.tarsos.dsp.io.jvm.JVMAudioInputStream;
import be.tarsos.dsp.pitch.PitchDetectionHandler;
import be.tarsos.dsp.pitch.PitchDetectionResult;
import be.tarsos.dsp.pitch.PitchProcessor;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class AudioAnalyzer {
    private List<Note> detectedNotes = new ArrayList<>();
    private AudioDispatcher dispatcher;
    private double minPitch = 50.0;
    private double maxPitch = 8000.0;

    public void analyzePitch(String filePath) throws IOException {
        detectedNotes.clear();
        
        File file = new File(filePath);
        AudioDispatcher dispatcher = AudioDispatcher.fromPipe(file.getAbsolutePath(), 22050, 4096, 0);
        
        PitchDetectionHandler pitchDetectionHandler = new PitchDetectionHandler() {
            @Override
            public void handlePitch(PitchDetectionResult result, AudioEvent event) {
                if (result.hasPitch()) {
                    float pitch = result.getPitch();
                    double time = event.getTimeStamp();
                    Note note = new Note(pitch, time, detectNote(pitch));
                    detectedNotes.add(note);
                }
            }
        };
        
        dispatcher.addAudioProcessor(new PitchProcessor(PitchProcessor.PitchEstimationAlgorithm.FFT_YIN,
                22050, 4096, pitchDetectionHandler));
        
        Thread thread = new Thread(dispatcher);
        thread.setDaemon(true);
        thread.start();
    }

    private String detectNote(float frequency) {
        String[] notes = {"C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"};
        double a4 = 440.0;
        double c0 = a4 * Math.pow(2, -4.75);
        
        double h = 12 * Math.log(frequency / c0) / Math.log(2);
        int octave = (int) Math.floor(h / 12);
        int n = (int) Math.round(h % 12);
        
        return notes[n] + octave;
    }

    public List<Note> getDetectedNotes() {
        return detectedNotes;
    }

    public static class Note {
        public float frequency;
        public double time;
        public String noteName;
        public int octave;

        public Note(float frequency, double time, String noteName) {
            this.frequency = frequency;
            this.time = time;
            this.noteName = noteName;
            this.octave = Integer.parseInt(noteName.replaceAll("[^0-9]", ""));
        }

        @Override
        public String toString() {
            return String.format("%.2f Hz - %s at %.2fs", frequency, noteName, time);
        }
    }
}
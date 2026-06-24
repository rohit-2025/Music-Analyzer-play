package com.musicanalyzer.audio;

import java.util.*;

public class InstrumentDetector {
    private Set<String> detectedInstruments = new HashSet<>();

    public void detectInstruments(List<AudioAnalyzer.Note> notes) {
        if (notes.isEmpty()) return;
        
        detectedInstruments.clear();
        
        // Analyze frequency patterns to detect instruments
        double avgFrequency = notes.stream()
                .mapToDouble(n -> n.frequency)
                .average()
                .orElse(0);
        
        double frequencyRange = notes.stream()
                .mapToDouble(n -> n.frequency)
                .max()
                .orElse(0) - notes.stream()
                .mapToDouble(n -> n.frequency)
                .min()
                .orElse(0);
        
        // Simple heuristics for instrument detection
        if (avgFrequency < 200) {
            detectedInstruments.add("Drums");
            detectedInstruments.add("Bass");
        }
        if (avgFrequency >= 200 && avgFrequency < 500) {
            detectedInstruments.add("Piano");
            detectedInstruments.add("Strings");
        }
        if (avgFrequency >= 500 && avgFrequency < 1000) {
            detectedInstruments.add("Guitar (Acoustic)");
            detectedInstruments.add("Vocals");
        }
        if (avgFrequency >= 1000) {
            detectedInstruments.add("Violin");
            detectedInstruments.add("Flute");
        }
        
        if (frequencyRange > 2000) {
            detectedInstruments.add("Orchestra");
        }
    }

    public Set<String> getDetectedInstruments() {
        return detectedInstruments;
    }

    public void addInstrument(String instrument) {
        detectedInstruments.add(instrument);
    }

    public void clearInstruments() {
        detectedInstruments.clear();
    }
}
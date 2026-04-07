package org.example.model;

public enum Mood {
    HAPPY(" Happy"),
    SAD(" Sad"),
    STRESSED(" Stressed"),
    TIRED(" Tired"),
    ANGRY(" Angry");

    private final String label;

    Mood(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
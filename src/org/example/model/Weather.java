package org.example.model;

public enum Weather {
    SUNNY(" Sunny"),
    HOT(" Hot"),
    RAINY(" Rainy"),
    CLOUDY(" Cloudy"),
    SNOWY(" Snowy");

    private final String label;

    Weather(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
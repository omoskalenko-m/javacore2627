package edu.sau.basicJavaLabs.lab3.model;

public enum Sex {
    MALE("ч"),
    FEMALE("ж");

    private final String label;

    Sex(String label) { this.label = label; }
    public String getLabel() { return label; }
}

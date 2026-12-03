package edu.sau.basicJavaLabs.lab3.model;

public abstract class StructuralUnit {
    private String name;
    private Human head;

    protected StructuralUnit() {}

    protected StructuralUnit(String name, Human head) {
        this.name = name;
        this.head = head;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Human getHead() { return head; }
    public void setHead(Human head) { this.head = head; }

    public abstract String getHeadPosition();
}

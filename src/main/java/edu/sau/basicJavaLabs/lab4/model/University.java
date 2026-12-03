package edu.sau.basicJavaLabs.lab4.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class University extends StructuralUnit {
    private List<Faculty> faculties = new ArrayList<>();

    public University() {}
    public University(String name, Human head) { super(name, head); }

    public void addFaculty(Faculty faculty) { faculties.add(faculty); }
    public List<Faculty> getFaculties() { return faculties; }

    @Override
    public String getHeadPosition() { return "ректор"; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        University that = (University) o;
        return Objects.equals(faculties, that.faculties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), faculties);
    }
}

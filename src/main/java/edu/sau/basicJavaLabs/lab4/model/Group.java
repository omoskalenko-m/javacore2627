package edu.sau.basicJavaLabs.lab4.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Group extends StructuralUnit {
    private List<Student> students = new ArrayList<>();

    public Group() {}
    public Group(String name, Human head) { super(name, head); }

    public void addStudent(Student student) { students.add(student); }
    public List<Student> getStudents() { return students; }

    @Override
    public String getHeadPosition() { return "куратор"; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Group group = (Group) o;
        return Objects.equals(students, group.students);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), students);
    }
}

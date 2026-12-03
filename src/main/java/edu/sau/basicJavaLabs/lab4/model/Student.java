package edu.sau.basicJavaLabs.lab4.model;

import java.util.Objects;

public class Student extends Human {
    private String recordBookNumber;

    public Student() {}

    public Student(Human person, String recordBookNumber) {
        super(person.getFirstName(), person.getLastName(), person.getPatronymic(), person.getSex());
        this.recordBookNumber = recordBookNumber;
    }

    public String getRecordBookNumber() { return recordBookNumber; }
    public void setRecordBookNumber(String recordBookNumber) { this.recordBookNumber = recordBookNumber; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Student student = (Student) o;
        return Objects.equals(recordBookNumber, student.recordBookNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), recordBookNumber);
    }

    @Override
    public String toString() {
        return super.toString() + ", залікова книжка " + recordBookNumber;
    }
}

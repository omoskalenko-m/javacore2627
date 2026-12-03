package edu.sau.basicJavaLabs.lab3.model;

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
    public String toString() {
        return super.toString() + ", залікова книжка " + recordBookNumber;
    }
}

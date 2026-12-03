package edu.sau.basicJavaLabs.lab3.controller;

import edu.sau.basicJavaLabs.lab3.model.Student;

public class StudentCreator {
    private final HumanCreator humanCreator;

    public StudentCreator(HumanCreator humanCreator) { this.humanCreator = humanCreator; }

    public Student create(String groupName, int index) {
        String recordBook = groupName + "/" + String.format("%02d", index);
        return new Student(humanCreator.create(), recordBook);
    }
}

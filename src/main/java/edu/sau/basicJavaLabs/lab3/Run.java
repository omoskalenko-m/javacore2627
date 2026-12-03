package edu.sau.basicJavaLabs.lab3;

import edu.sau.basicJavaLabs.lab3.controller.UniversityCreator;
import edu.sau.basicJavaLabs.lab3.model.*;

public class Run {
    private static final String INDENT = "  ";
    private static final String UNIVERSITY_NAME =
            "Національний технічний університет «Дніпровська політехніка»";

    public static void main(String[] args) {
        University university = createTypicalUniversity();
        printStructure(university);
    }

    public static University createTypicalUniversity() {
        return new UniversityCreator(2, 2, 2, 3).create(UNIVERSITY_NAME);
    }

    private static void printStructure(University university) {
        System.out.println("Університет: " + formatUnit(university));
        for (Faculty faculty : university.getFaculties()) {
            System.out.println(INDENT + formatUnit(faculty));
            for (Department department : faculty.getDepartments()) {
                System.out.println(INDENT.repeat(2) + formatUnit(department));
                for (Group group : department.getGroups()) {
                    System.out.println(INDENT.repeat(3) + "Група: " + formatUnit(group));
                    int num = 1;
                    for (Student student : group.getStudents()) {
                        System.out.println(INDENT.repeat(4) + num++ + ". " + student);
                    }
                }
            }
        }
    }

    private static String formatUnit(StructuralUnit unit) {
        return unit.getName() + " [" + unit.getHeadPosition() + ": " + unit.getHead().getShortName() + "]";
    }
}

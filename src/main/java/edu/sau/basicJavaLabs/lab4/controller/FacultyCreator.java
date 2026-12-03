package edu.sau.basicJavaLabs.lab4.controller;

import edu.sau.basicJavaLabs.lab4.model.Faculty;

public class FacultyCreator implements UnitCreator<Faculty> {
    private static final String[][] DEPARTMENTS = {
            {"Кафедра системного аналізу та управління", "124"},
            {"Кафедра програмного забезпечення комп'ютерних систем", "121"},
            {"Кафедра безпеки інформації та телекомунікацій", "125"},
            {"Кафедра інформаційних технологій та комп'ютерної інженерії", "123"}
    };

    private final HumanCreator humanCreator;
    private final DepartmentCreator departmentCreator;
    private final int departmentsCount;
    private int nextIndex = 0;

    public FacultyCreator(HumanCreator humanCreator, int departmentsCount, int groupsCount, int studentsCount) {
        this.humanCreator = humanCreator;
        this.departmentCreator = new DepartmentCreator(humanCreator, groupsCount, studentsCount);
        this.departmentsCount = departmentsCount;
    }

    @Override
    public Faculty create(String name) {
        Faculty faculty = new Faculty(name, humanCreator.create());
        for (int i = 0; i < departmentsCount; i++) {
            String[] info = DEPARTMENTS[nextIndex++ % DEPARTMENTS.length];
            faculty.addDepartment(departmentCreator.create(info[0], info[1]));
        }
        return faculty;
    }
}

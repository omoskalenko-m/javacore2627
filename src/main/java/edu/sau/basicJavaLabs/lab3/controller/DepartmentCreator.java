package edu.sau.basicJavaLabs.lab3.controller;

import edu.sau.basicJavaLabs.lab3.model.Department;

public class DepartmentCreator implements UnitCreator<Department> {
    private static final String ADMISSION_YEAR = "24ск";
    private final HumanCreator humanCreator;
    private final GroupCreator groupCreator;
    private final int groupsCount;

    public DepartmentCreator(HumanCreator humanCreator, int groupsCount, int studentsCount) {
        this.humanCreator = humanCreator;
        this.groupCreator = new GroupCreator(humanCreator, studentsCount);
        this.groupsCount = groupsCount;
    }

    @Override
    public Department create(String name) { return create(name, "124"); }

    public Department create(String name, String specialtyCode) {
        Department department = new Department(name, humanCreator.create());
        for (int i = 1; i <= groupsCount; i++) {
            String groupName = specialtyCode + "-" + ADMISSION_YEAR + "-" + i;
            department.addGroup(groupCreator.create(groupName));
        }
        return department;
    }
}

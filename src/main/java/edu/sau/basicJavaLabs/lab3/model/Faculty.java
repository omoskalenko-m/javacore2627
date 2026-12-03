package edu.sau.basicJavaLabs.lab3.model;

import java.util.ArrayList;
import java.util.List;

public class Faculty extends StructuralUnit {
    private List<Department> departments = new ArrayList<>();

    public Faculty() {}
    public Faculty(String name, Human head) { super(name, head); }

    public void addDepartment(Department department) { departments.add(department); }
    public List<Department> getDepartments() { return departments; }

    @Override
    public String getHeadPosition() { return "декан"; }
}

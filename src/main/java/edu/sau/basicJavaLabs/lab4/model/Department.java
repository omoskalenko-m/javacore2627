package edu.sau.basicJavaLabs.lab4.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Department extends StructuralUnit {
    private List<Group> groups = new ArrayList<>();

    public Department() {}
    public Department(String name, Human head) { super(name, head); }

    public void addGroup(Group group) { groups.add(group); }
    public List<Group> getGroups() { return groups; }

    @Override
    public String getHeadPosition() { return "завідувач"; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Department that = (Department) o;
        return Objects.equals(groups, that.groups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), groups);
    }
}

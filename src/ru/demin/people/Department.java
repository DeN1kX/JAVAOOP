package ru.demin.people;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    Employee boss;
    final List<Employee> employees = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Employee getBoss() {
        return boss;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void addEmployee(Employee employee) {
        if (employee != null) {
            employee.setDepartment(this);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employee != null && employee.department == this) {
            employee.setDepartment(null);
        }
    }

    public void setBoss(Employee newBoss) {
        if (newBoss == null) {
            boss = null;
            return;
        }
        newBoss.setDepartment(this);
        boss = newBoss;
    }
}
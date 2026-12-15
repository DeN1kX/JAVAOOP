package ru.demin.people;

public class Employee {
    private String name;
    Department department;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (this.department == department) return;

        if (this.department != null) {
            this.department.employees.remove(this);
            if (this.department.boss == this) {
                this.department.boss = null;
            }
        }

        this.department = department;

        if (department != null && !department.employees.contains(this)) {
            department.employees.add(this);
        }
    }

    @Override
    public String toString() {
        if (department == null) return name + " Не работает ни в одном отделе";
        if (department.boss == this) return name + " начальник отдела " + department.getName();
        return name + " работает в отделе " + department.getName();
    }
}
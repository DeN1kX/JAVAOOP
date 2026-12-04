package block_1_6;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    private Employee boss;
    private final List<Employee> employees = new ArrayList<>();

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
        if (employee == null) return;

        if (employee.getDepartment() == this) {
            if (!employees.contains(employee)) {
                employees.add(employee);
            }
            return;
        }

        Department oldDepartment = employee.getDepartment();

        if (oldDepartment != null) {
            oldDepartment.removeEmployee(employee);
        }

        employees.add(employee);
        employee.setDepartmentInternal(this);
    }

    public void removeEmployee(Employee employee) {
        if (employee == null) return;

        employees.remove(employee);

        if (boss == employee) {
            boss = null;
        }

        if (employee.getDepartment() == this) {
            employee.setDepartmentInternal(null);
        }
    }

    public void setBoss(Employee newBoss) {
        if (newBoss == null) {
            boss = null;
            return;
        }

        addEmployee(newBoss);
        boss = newBoss;
    }
}
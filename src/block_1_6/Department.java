package block_1_6;

import java.util.ArrayList;
import java.util.List;
import java.util.zip.DeflaterOutputStream;

public class Department {
    private  String name;
    private  Employee boss;
    private final List<Employee> employees = new ArrayList<>();

    public Department(String name){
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

    public void addEmployee(Employee empty){
        if(empty == null) return;
        if(!employees.contains(empty)){
            employees.add(empty);
        }empty.setDepartment(this);
    }

    public void setBoss(Employee newBoss) {
        if (newBoss == null) {
            this.boss = null;
            return;
        }
        addEmployee(newBoss);
        this.boss = newBoss;
    }
}

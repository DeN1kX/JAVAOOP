package block_1_6;

public class Employee {
    private String name;
    private Department department;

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

        if (department == null) {
            if (this.department != null) {
                this.department.removeEmployee(this);
            }
        } else {
            department.addEmployee(this);
        }
    }

    void setDepartmentInternal(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        if (department == null) return name + " Не работает ни в одном отделе";
        if (department.getBoss() == this) return name + " начальник отдела " + department.getName();
        return name + " работает в отделе " + department.getName();
    }
}
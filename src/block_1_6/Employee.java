package block_1_6;

public class Employee {
    private String name;
    private Department department;

    Employee(String name){
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if(this.department != null && this.department.getBoss()==this){
            this.department.setBoss(null);
        }
        this.department = department;
    }
    public String toString() {
        if (department == null) return name + " Не работает ни в одном отделе";
        if (department.getBoss() == this) return name + " начальник отдела " + department.getName();
        return name + " работает в отделе " + department.getName();
    }
}

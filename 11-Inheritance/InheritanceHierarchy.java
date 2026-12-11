
// A company manages employees. There are two types of employees: Developer and Manager.

class Employee {
    private String name;
    private int employeeId;

    Employee(String name, int employeeId){
        this.name = name;
        this.employeeId = employeeId;
    }

    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Id: " + employeeId);

    }

    public int calculateSalary() {
        return 20000;
    }
}

public class InheritanceHierarchy {
    public static void main(String[] args) {

    }
}

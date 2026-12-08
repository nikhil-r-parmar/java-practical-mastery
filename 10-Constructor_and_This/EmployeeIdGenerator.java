
// Combined Static, Constructors and Encapsulation

class Employee {
    static int totalEmployees = 0;
    private int employeeId;
    private int salary;

    Employee() {
        this(101, 2000);
    }

    Employee(int employeeId, int salary) {
        this.employeeId = employeeId;
        this.salary = salary;
        totalEmployees++;
    }

    public int getEmpId() {
        return employeeId;
    }

    public int getSalary() {
        return salary;
    }

    public static int getTotEmp() {
        return totalEmployees;
    }
}

public class EmployeeIdGenerator {
    public static void main(String[] args) {

    }
}

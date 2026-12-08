
// Create an employee record system combining all four topics.

class Employee {
    static int totalEmployees = 0;
    static int companyCode;
    private int employeeId;
    private int salary;

    static {
        companyCode = 500;
        System.out.println("Company Initiallized");
    }

    Employee() {
        this(101, 20000);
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

public class JavaCapstone {
    public static void main(String[] args) {
        
    }
}

// A company maintains employee records. Every employee belongs to the same company, but each employee has a different name represented by an integer employee ID and a different salary.

class Employee {
    static int companyCode = 800;
    static int totalEmployees = 0;
    int employeeId;
    int salary;

    void register() {
        totalEmployees++;
    }
}

public class StaticVsInstance {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.employeeId = 201;
        e1.salary = 25000;

        e2.employeeId = 202;
        e2.salary = 25000;

        e3.employeeId = 203;
        e3.salary = 25000;

    }
}

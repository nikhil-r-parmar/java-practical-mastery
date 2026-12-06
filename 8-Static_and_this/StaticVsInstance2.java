
// A company maintains a shared company code and individual employee salaries.

class Employee {
    static int companyCode = 700;
    int salary;

    static void displayComapanyCode() {
        System.out.println("Company Code: " + companyCode);
    }

    public void displaySalary() {
        System.out.println("Employee Salary: " + salary);
    }

}

public class StaticVsInstance2 {
    public static void main(String[] args) {

    }
}

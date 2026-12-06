
// A company maintains a shared company code and individual employee salaries.

class Employee {
    static int companyCode;
    int salary;
}

public class StaticAndDefault {
    public static void main(String[] args) {
        
        System.out.println("Default Company Code: " + Employee.companyCode);

    }
}

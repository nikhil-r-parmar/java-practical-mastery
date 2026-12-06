
//A student record stores individual marks and provides a static method to display a fixed school message.

class Student {
    static int schoolCode = 500;
    int marks;

    static void displaySchoolCode() {
        System.out.println("School Code: " + schoolCode);
    }
}

public class StaticMethodRestrictions {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.marks = 75;
        s2.marks = 90;

    }
}

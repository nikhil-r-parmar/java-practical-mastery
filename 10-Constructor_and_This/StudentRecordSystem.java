
// Create a student record system using static members, encapsulation, constructors, and this.

class Student {
    static int totalStudents = 0;
    private int rollNo;
    private int marks;

    Student() {
        this(75);
    }

    Student(int rollNo) {
        this(rollNo, 80);
    }

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

}

public class StudentRecordSystem {
    public static void main(String[] args) {
        
    }
}

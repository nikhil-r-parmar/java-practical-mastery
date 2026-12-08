
// Now practise chaining across three constructors.

class Student {
    int rollNo;
    int marks;

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    Student(int rollNo) {
        this.rollNo = rollNo;
    }

    Student() {
        this(101);
    }

    public void displayDetails() {
        System.out.println("Roll No.: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class MultiLevelConstructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(102);
        Student s3 = new Student(103, 95);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

    }
}

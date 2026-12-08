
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
}

public class MultiLevelConstructor {
    public static void main(String[] args) {

    }
}


// Until now, we used different parameter names and field names.
// Java's this keyword refers to the current object.
// When a constructor parameter and an instance variable have the same name, this.fieldName refers to the current object's field.

class Student {
    int rollNo;
    int marks;

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        
    }
}

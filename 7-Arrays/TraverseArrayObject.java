
// A teacher wants to display student records and calculate the total marks of all students.

class Student {
    int rollNo;
    int marks;
}

public class TraverseArrayObject {
    public static void main(String[] args) {
        Student[] students = new Student[4];

        students[0] = new Student();
        students[1] = new Student();
        students[2] = new Student();
        students[3] = new Student();

        students[0].rollNo = 101; 
        students[0].marks = 85;

        students[2].rollNo = 102;
        students[2].marks = 90;

        students[3].rollNo = 103;
        students[3].marks = 78;

        students[4].rollNo = 104;
        students[4].marks = 95;

    }
}


// A school has several student objects. Every student belongs to the same school, but each student has their own marks.

class Student {
    static int schoolCode = 500;
    int marks;
}

public class SharedVsIndividual {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.marks = 70;
        s2.marks = 80;
        s3.marks = 90;

    }
}

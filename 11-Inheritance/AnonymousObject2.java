
// Anonymous Objects: Passing as an Argument

class Student {
    private String name;
    private int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

}

class StudentPrinter {

    String name;
    int marks;

    StudentPrinter(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void displayStudent() {
        System.out.println("\nStudent Name: " + new Student(name, marks).getName());
        System.out.println("Student Marks: " + new Student(name, marks).getMarks());
    }
}

public class AnonymousObject2 {
    public static void main(String[] args) {
        new StudentPrinter("Rahul", 85).displayStudent();;
    }
}

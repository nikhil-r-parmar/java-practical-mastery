
// A setter is a public method used to update a private field.
// Validation inside a setter allows us to control which values are accepted.

class Student {
    private int marks;

    public void setmarks(int newMarks) {
        if(newMarks >= 0 && newMarks <= 100) {
            marks = newMarks;
        } else {
            System.out.println("Invalid Marks");
        }
    }
}

public class Setters {
    public static void main(String[] args) {

    }
}

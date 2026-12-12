
// Create a small student information program using one named package and one Main class in the default package.
import com.college.student.StudentRecord;

public class Main {
    public static void main(String[] args) {
        StudentRecord s = new StudentRecord("Rahul", 101);
        s.displayDetails();
    }
}


// Build a University Management System using all five topics from this training.


// person class that handles details about person.
class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

}


// student class that handles person's student related details.
class Student extends Person {
    private int rollNo;

    Student(int rollNo, String name, int age) {
        super(name, age);
        this.rollNo = rollNo;
    }

    @Override
    public void displayDetails() {
        System.out.println("Roll No: " + rollNo);
    }

}


public class UniversityManagementSystem {
    public static void main(String[] args) {

    }
}

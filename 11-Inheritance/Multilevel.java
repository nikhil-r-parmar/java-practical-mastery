
// - Multilevel inheritance creates a chain of inheritance.
// - Class B extends Class A
// - Class C extends Class B.

class Person {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {
    private int rollNo;

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }
}

public class Multilevel {
    public static void main(String[] args) {
        
    }
}

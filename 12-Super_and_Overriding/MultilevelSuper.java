

// Every class in a multilevel chain can have a parameterized constructor.

class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {

}

class Monitor extends Student {

}

public class MultilevelSuper {
    public static void main(String[] args) {
        
    }
}

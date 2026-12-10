
// - super(...) calls a superclass constructor.
// - It passes values from the subclass constructor to the superclass constructor.
// - The superclass constructor executes before the subclass constructor body.
// - super(...) must be the first statement inside the subclass constructor.

class Person {
    private String name;
    private int age;

    public void setPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class Super {
    public static void main(String[] args) {
        
    }
}

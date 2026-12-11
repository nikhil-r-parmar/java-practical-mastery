
// - Static methods are hidden, not overridden.
// - Private methods cannot be overridden.
// - Constructors cannot be overridden.

class Parent {

    Parent() {
        System.out.println("Parent Constructor");
    }

    public static void showMessage() {
        System.out.println("Parent Message");
    }

    private void displayInfo() {
        System.out.println("Private Message");
    }
}

public class CannotOverrider {
    public static void main(String[] args) {
        
    }
}

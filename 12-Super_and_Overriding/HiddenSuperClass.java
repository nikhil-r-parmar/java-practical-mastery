
// - A subclass can declare a field with the same name as a superclass field.
// - This is called field hiding.
// - super.fieldName accesses the superclass field.
// - this.fieldName accesses the subclass field.
// - Both fields exist separately.

class Vehicle {
    private String brand = "Toyota";
}

public class HiddenSuperClass {
    public static void main(String[] args) {
        
    }
}

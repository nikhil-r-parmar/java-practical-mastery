
// - A subclass can declare a field with the same name as a superclass field.
// - This is called field hiding.
// - super.fieldName accesses the superclass field.
// - this.fieldName accesses the subclass field.
// - Both fields exist separately.

class Vehicle {
    private String brand = "Toyota";
}

class Car extends Vehicle {
    private String brand = "BMW";

    public void displayBrand() {
        
    }
}

public class HiddenSuperClass {
    public static void main(String[] args) {
        
    }
}

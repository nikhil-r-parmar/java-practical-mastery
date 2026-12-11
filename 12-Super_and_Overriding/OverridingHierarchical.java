

class Vehicle {
    public void start() {
        System.out.println("Vehicle Starts");
    }
}

class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car Starts");
    }
}

class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bike Starts");
    }
}

public class OverridingHierarchical {
    public static void main(String[] args) {
        
    }
}

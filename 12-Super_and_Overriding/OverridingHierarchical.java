

class Vehicle {
    public void makeSound() {
        System.out.println("Animal Makes Sound");
    }
}

class Car extends Vehicle {
    @Override
    public void makeSound() {
        System.out.println("Dog Makes Sound");
    }
}

class Bike extends Vehicle {
    @Override
    public void makeSound() {
        System.out.println("Puppy Makes Sound");
    }
}

public class OverridingHierarchical {
    public static void main(String[] args) {
        
    }
}

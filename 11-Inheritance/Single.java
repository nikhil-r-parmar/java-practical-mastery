
// Create a Vehicle superclass and a Car subclass.

class Vehicle {
    private String brand;
    private int speed;

    public void setDetails(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public void setNoOfDoors(int doors) {
        numberOfDoors = doors
    }

    public int getNoOfDoors() {
        return numberOfDoors;
    }
}

public class Single {
    public static void main(String[] args) {
        
    }
}

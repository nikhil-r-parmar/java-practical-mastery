
// A company wants a class named SmartDevice to reuse features from both Phone and Camera.
// The proposed design is invalid because a Java class can extend only one class.
// Redesign it using a valid class inheritance structure.

class Device {
    private String brand;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String setBrand() {
        return brand;
    }
}

class Phone extends Device {
    private int phoneNumber;

    public void setNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }
}

class Camera extends Device {
    private int megapixels;

    public void setMP(int megapixels) {
        this.megapixels = megapixels;
    }

    public int getMP() {
        return megapixels;
    }
}

class SmartDevice extends Camera {
    private String deviceName;

    public void setDevice(String device) {
        deviceName = device;
    }

    public String getDevice() {
        return deviceName;
    }
}

public class MultipleHybrid {
    public static void main(String[] args) {
        Phone p = new Phone();
        Camera c = new Camera();
        SmartDevice smartD = new SmartDevice();


    }
}
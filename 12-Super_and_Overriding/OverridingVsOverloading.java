
// Create a Calculator superclass and a ScientificCalculator subclass.

class Calculator {
    public int calculate(int number) {
        return number * number;
    }
}

class ScientificCalculator extends Calculator {
    @Override
    public int calculate(int number) {
        return number*number*number;
    }
}

public class OverridingVsOverloading {
    public static void main(String[] args) {
        
    }
}

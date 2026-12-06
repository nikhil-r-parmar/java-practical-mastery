
// A school wants to initialize its shared school code using a static block.

class School {
    static int schoolCode;
    static {
        System.out.println("Static Block Executed");
        schoolCode = 1500;
    }
}

public class InitializeStatic {
    public static void main(String[] args) {
        System.out.println("Main Method Started");
        System.out.println("School Code: " + School.schoolCode);
        

    }
}

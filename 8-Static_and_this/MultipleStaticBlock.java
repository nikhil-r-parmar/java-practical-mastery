
// A company uses multiple static blocks to initialize its shared company information.

class Company {
    static int companyCode;
    static int totalBranches;

    static {
        System.out.println("First Static Block");
        companyCode = 500;
    }

    static {
        System.out.println("Second Static Block");
        totalBranches = 10;
    }
}

public class MultipleStaticBlock {
    public static void main(String[] args) {

    }
}

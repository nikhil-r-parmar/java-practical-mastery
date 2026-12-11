
// Create a BankAccount superclass and a SavingsAccount subclass.

class BankAccount {
    private int calculateInterest() {
        return 4;
    }
}

class SavingAccount extends BankAccount {
    @Override
    public int calculateInterest() {
        return 7;
    }
}

public class OverridingRules {
    public static void main(String[] args) {
        
    }
}

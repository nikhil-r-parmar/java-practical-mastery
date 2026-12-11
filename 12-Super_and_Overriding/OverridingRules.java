
// Create a BankAccount superclass and a SavingsAccount subclass.

class BankAccount {
    public int calculateInterest() {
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
        SavingAccount s = new SavingAccount();

        System.out.println("Interest Rate: " + s.calculateInterest());
        
    }
}


// Now combine private fields, getters, setters, and validation into one class.

class Account {
    private int accountNumber = 1001;
    private int balance = 5000;

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }


    public void setBalance(int newBalance) {
        if(newBalance < 0) {
            balance = newBalance;
        } else {
            System.out.println("Invalid Balance");
        }
    }
}

public class FullyEncapsuled {
    public static void main(String[] args) {

    }
}

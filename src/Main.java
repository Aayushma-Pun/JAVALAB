// Custom Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException() {
        super("Not enough balance!");

    }
}
class BankAccount {
    double balance = 5000;
    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            System.out.println("Balance is only: " + balance);
            throw new InsufficientBalanceException();
        }
        balance = balance - amount;
        System.out.println("Withdraw successful!");
        System.out.println("Balance left: " + balance);
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Name:Aayushma Pun");
        BankAccount acc = new BankAccount();
        try {
            acc.withdraw(6000); // too much money
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
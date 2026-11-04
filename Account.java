package transaction;

public class Account {
    public int accountNumber;
    public double balance;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amt) {
        balance = balance + amt;
        System.out.println("Amount deposited: " + amt);
    }

    public void withdraw(double amt) {
        if (amt<=balance) {
            balance=balance-amt;
            System.out.println("Amount withdrawn: " + amt);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
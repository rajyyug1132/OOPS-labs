package transaction;

public class Account {
    private long accountNumber;
    private double balance;

    public Account(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("Deposited Rs." + amount + " | New Balance: Rs." + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Withdrawal of Rs." + amount + " failed: Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrew Rs." + amount + " | New Balance: Rs." + balance);
        return true;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

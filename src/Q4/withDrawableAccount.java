package Q4;

public class withDrawableAccount implements account {
    private double balance;

    public void deposit(double amount) {
        balance += amount;
    } 
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Withdrawals not allowed on Fixed Term accounts");
        }
        balance -= amount;
    }
    public double getBalance() {
        return balance;
    }
}

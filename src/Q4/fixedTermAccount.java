package Q4;

public class fixedTermAccount implements account {
    private double balance;

    public void deposit(double amount) {
        balance += amount;
    } 
    public double getBalance() {
        return balance;
    }
}

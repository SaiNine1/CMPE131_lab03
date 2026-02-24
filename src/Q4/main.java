package Q4;

public class main {
    public static void main(String[] args) {
        withDrawableAccount withDrawableAccount = new withDrawableAccount();
        withDrawableAccount.deposit(200);
        withDrawableAccount.withdraw(50);
        System.out.println("Balance: " + withDrawableAccount.getBalance());

        fixedTermAccount fixed = new fixedTermAccount();
        fixed.deposit(500);
        System.out.println("Fixed account created.");
    }
}

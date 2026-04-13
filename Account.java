public class Account {

    String accountHolder;
    double balance;

    public Account(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
throw new RuntimeException("Insufficient balance");        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}
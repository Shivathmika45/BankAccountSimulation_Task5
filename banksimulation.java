import java.util.ArrayList;
import java.util.List;

class Account {
    private String accountHolder;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount + ", Balance: " + balance);
        } else {
            transactionHistory.add("Failed deposit attempt: " + amount + " (Invalid amount)");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrew: " + amount + ", Balance: " + balance);
        } else {
            transactionHistory.add("Failed withdrawal attempt: " + amount + " (Insufficient funds)");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactionHistory() {
        System.out.println("Transaction History for " + accountHolder + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Account acc1 = new Account("John Doe", 1000);
        acc1.deposit(500);
        acc1.withdraw(200);
        acc1.withdraw(1500); // Failed withdrawal now logged in history
        acc1.printTransactionHistory();
    }
}

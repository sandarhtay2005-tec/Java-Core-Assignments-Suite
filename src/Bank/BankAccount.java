package Bank;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BankAccount {

    String accountNumber;
    String accountHolder;
    double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0.");
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    void withdraw(double amount) throws InsufficientAmountException {
        if (amount > balance) {
            throw new InsufficientAmountException(
                    "Insufficient balance. Tried to withdraw " + amount + ", but balance is " + balance
            );
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
    }

    void checkBalance() {
        System.out.println("Account [" + accountNumber + "] (" + accountHolder + ") Balance: " + balance);
    }

    void loadAccountFromFile(String filename) throws IOException {
        // try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("Reading account data from " + filename + ":");
            while ((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
        }
    }

    static void calculateInterest(String input) throws NumberFormatException {
        double principal = Double.parseDouble(input); // triggers NumberFormatException if invalid
        double rate = 0.05; // 5%
        double interest = principal * rate;
        System.out.println("Interest for " + principal + " at 5%: " + interest);
    }
}

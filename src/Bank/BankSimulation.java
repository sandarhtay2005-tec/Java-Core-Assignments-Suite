package Bank;

import java.io.IOException;

public class BankSimulation {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-1001", "Aung Aung", 500.0);
        account.checkBalance();

        // Deposit valid amount
        try {
            account.deposit(250.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction Complete");
        }

        // Withdraw more than balance -> InsufficientAmountException
        try {
            account.withdraw(5000.0);
        } catch (InsufficientAmountException e) {
            System.out.println("Withdraw Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction Complete");
        }

        // calculateInterest("abc") -> NumberFormatException
        try {
            BankAccount.calculateInterest("abc");
        } catch (NumberFormatException e) {
            System.out.println("Interest Error: Invalid number format -> " + e.getMessage());
        } finally {
            System.out.println("Transaction Complete");
        }

        // Load from non-existent file -> IOException
        try {
            account.loadAccountFromFile("non_existent_account.txt");
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction Complete");
        }
    }
}

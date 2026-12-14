
package bank;

import java.util.ArrayList;

public class Bank {

    // Store multiple bank accounts
    private ArrayList<BankAccount> accounts;

    // Constructor
    public Bank() {

        accounts = new ArrayList<>();
        
    }
    
    
    

    // Add new account

public void addAccount(BankAccount account) {

    // Check valid account number
    if (account.getAccountNumber() <= 0) {
        System.out.println("Invalid account number!");
        return;
    }

    // Check negative initial balance
    if (account.getBalance() < 0) {
        System.out.println("Initial balance cannot be negative!");
        return;
    }

    // Check duplicate account number
    if (findAccount(account.getAccountNumber()) != null) {
        System.out.println("Account number already exists!");
        return;
    }

    accounts.add(account);
    System.out.println("Account added successfully!");
}

    // Search account using account number
    public BankAccount findAccount(int accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                return account;
            }
        }

        return null;
    }

    // Display all accounts
    public void displayAllAccounts() {

        System.out.println("\n===== ALL BANK ACCOUNTS =====");

        for (BankAccount account : accounts) {

            account.displayAccountDetails();

            System.out.println("--------------------");
        }
    }




public void depositToAccount(int accountNumber, double amount) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {

        account.deposit(amount);

    } else {

        System.out.println("Account not found!");
    }
}


public void withdrawFromAccount(int accountNumber, double amount) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {

        account.withdraw(amount);

    } else {

        System.out.println("Account not found!");
    }
}
}

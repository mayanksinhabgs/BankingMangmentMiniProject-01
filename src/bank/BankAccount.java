package bank;


import java.util.ArrayList; 

public class BankAccount {
	// make account properties through variables  and make them private keywords --> it means these variables dosen't directly access through outside the classs
	// this is called encapsulation 
	private String accountHolder;
	private int accountNumber;
	private double balance;
	
	
	// Store transaction history
    private ArrayList<Transaction> transactions;
	
	//constructor 
	// thrgh this whenever we write new BAnkAccount() , constructor automatically call 
	
	public BankAccount(String accountHolder, int accountNumber , double balance ) {
		
		this.accountHolder = accountHolder;
		this.accountNumber = accountNumber;
		this.balance = balance;
		
		   transactions = new ArrayList<>();
		
	}
	
	//display account details
	public void displayAccountDetails() {
		System.out.println("Account Holder : " + accountHolder);
		System.out.println("Account Number : " + accountNumber);
		System.out.println("Balance : " + balance );
		
	}
	
	//check balance 
	// to read private balance safely we make getter method 
	public double getBalance() {
		return balance;
	}
	
	//Deposit Money
	public void deposit(double amount ) {
		if(amount > 0) {
			balance = balance + amount;
			 // Save transaction
            transactions.add(new Transaction("DEPOSIT", amount));

            System.out.println("Amount deposited: " + amount);

        } else {

            System.out.println("Invalid deposit amount!");
        }
    }
	// Withdraw money 
	public void withdraw(double amount ) {
		if(amount <= 0) {
			System.out.println("Invalid withdraw amount!");
			
		}
		else if(amount > balance ) {
			System.out.println("insufficient balance !");
			
		}
		else {
			balance = balance - amount;

            // Save transaction
            transactions.add(new Transaction("WITHDRAWAL", amount));

            System.out.println("Amount withdrawn: " + amount);
        }
    }
	
	 // Display transaction history
    public void displayTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {

            System.out.println("No transactions found.");

        } else {

            for (Transaction t : transactions) {

                t.displayTransaction();
            }
        }
    }

	public int getAccountNumber() {
		// TODO Auto-generated method stub
		return accountNumber;
	}
}

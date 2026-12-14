package bank;


public class SavingsAccount extends BankAccount {
	private double minimumBalance = 1000;
	
	public SavingsAccount(String name, int accountNumber , double balance ) {
		
		super (name, accountNumber,balance);
		
	}
	
	public void withdraw (double amount ) {
		if(amount <= 0) {
			System.out.println("Inavalid withdraw amount !");
			
		}
		
		else if (getBalance() - amount < minimumBalance) {
			System.out.println("Minimum balance of 1000 must be maintained ");
			
		}
		
		else {
			super.withdraw(amount);
		}
	}

}

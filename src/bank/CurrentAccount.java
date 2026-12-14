package bank;

public class CurrentAccount extends BankAccount {
	private double withdrawlLimit = 20000;
	
	//Constructor
	public CurrentAccount (String name , int accountNumber , double balance ) {
		super (name, accountNumber , balance );
		
	}
	public void withdraw (double amount ) {
		if(amount > withdrawlLimit) {
			System.out.println("Withdrawal limit exceeded !");
			
		
		} else {
			super.withdraw(amount);
			
		}
	}

}

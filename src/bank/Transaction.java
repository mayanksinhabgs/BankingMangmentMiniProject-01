package bank;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Transaction {
	private String type;
	private double amount;
	private LocalDateTime dateTime;
	
	
	public Transaction(String type, double amount) {
		this.type = type;
		this.amount = amount;
		this.dateTime = LocalDateTime.now();
		
	}
	public void displayTransaction() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		System.out.println(
				type + " | Amount: " + amount +
	            " | Date: " + dateTime.format(formatter)
	        );
				
	}
	

}

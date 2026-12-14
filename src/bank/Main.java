

package bank;

import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n========== WELCOME TO JAVA BANK ==========");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. View Transaction History");
            System.out.println("7. Display All Accounts");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                choice = 0;
                continue;
            }
            
            switch (choice) {

                case 1:

                    System.out.print("Enter account holder name: ");
                    String savingsName = sc.nextLine();

                    System.out.print("Enter account number: ");
                    int savingsNumber = sc.nextInt();
                    System.out.print("Enter initial balance: ");
                    double savingsBalance = sc.nextDouble();

                    if (savingsBalance < 0) {
                        System.out.println("Balance cannot be negative!");
                        break;
                    }

                    SavingsAccount savings =
                        new SavingsAccount(savingsName, savingsNumber, savingsBalance);

                    bank.addAccount(savings);
                    break;

                case 2:

                    System.out.print("Enter account holder name: ");
                    String currentName = sc.nextLine();

                    System.out.print("Enter account number: ");
                    int currentNumber = sc.nextInt();

                    System.out.print("Enter initial balance: ");
                    double currentBalance = sc.nextDouble();

                    if (currentBalance < 0) {
                        System.out.println("Balance cannot be negative!");
                        break;
                    }

                    CurrentAccount current =
                        new CurrentAccount(currentName, currentNumber, currentBalance);

                    bank.addAccount(current);
                    break;

                case 3:

                    System.out.print("Enter account number: ");
                    int depositNumber = sc.nextInt();

                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();

                    bank.depositToAccount(depositNumber, depositAmount);

                    break;

                case 4:

                    System.out.print("Enter account number: ");
                    int withdrawNumber = sc.nextInt();

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();

                    bank.withdrawFromAccount(withdrawNumber, withdrawAmount);

                    break;

                case 5:

                    System.out.print("Enter account number: ");
                    int balanceNumber = sc.nextInt();

                    BankAccount balanceAccount =
                        bank.findAccount(balanceNumber);

                    if (balanceAccount != null) {

                        System.out.println("Available Balance: "
                                + balanceAccount.getBalance());

                    } else {

                        System.out.println("Account not found!");
                    }

                    break;

                case 6:

                    System.out.print("Enter account number: ");
                    int historyNumber = sc.nextInt();

                    BankAccount historyAccount =
                        bank.findAccount(historyNumber);

                    if (historyAccount != null) {

                        historyAccount.displayTransactions();

                    } else {

                        System.out.println("Account not found!");
                    }

                    break;

                case 7:

                    bank.displayAllAccounts();

                    break;

                case 8:

                    System.out.println("Thank you for using Java Bank!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}

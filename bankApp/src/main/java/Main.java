import java.util.Scanner;

import model.Account;
import service.BankManager;

public class Main {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);
		        BankManager accountManager = new BankManager();

		        int choice;
		        do {
		            System.out.println("\n--- Bank Menu ---");
		            System.out.println("1. Add Account");
		            System.out.println("2. Deposit");
		            System.out.println("3. Withdraw");
		            System.out.println("4. Display Account Details");
		            System.out.println("5. Calculate Interest");
		            System.out.println("6. Get Account Count");
		            System.out.println("7. Get Balance");
		            System.out.println("8. Exit");
		            System.out.print("Enter choice: ");
		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    System.out.print("Enter Account Number: ");
		                    String accNo = sc.next();
		                    System.out.print("Enter Account Holder Name: ");
		                    String name = sc.next();
		                    System.out.print("Enter Initial Balance: ");
		                    double bal = sc.nextDouble();
		                    Account account = new Account(accNo, name, bal);
		                    accountManager.addAccount(account);
		                    System.out.println("Account created successfully!");
		                    break;

		                case 2:
		                    System.out.print("Enter Account Number: ");
		                    accNo = sc.next();
		                    Account depAcc = accountManager.findAccount(accNo);
		                    if (depAcc != null) {
		                        System.out.print("Enter Amount: ");
		                        depAcc.deposit(sc.nextDouble());
		                    } else {
		                        System.out.println("Account not found.");
		                    }
		                    break;

		                case 3:
		                    System.out.print("Enter Account Number: ");
		                    accNo = sc.next();
		                    Account witAcc = accountManager.findAccount(accNo);
		                    if (witAcc != null) {
		                        System.out.print("Enter Amount: ");
		                        witAcc.withdraw(sc.nextDouble());
		                    } else {
		                        System.out.println("Account not found.");
		                    }
		                    break;

		                case 4:
		                    System.out.print("Enter Account Number: ");
		                    accNo = sc.next();
		                    Account acc = accountManager.findAccount(accNo);
		                    if (acc != null) {
		                        acc.displayAccountDetails();
		                    } else {
		                        System.out.println("Account not found.");
		                    }
		                    break;

		                case 5:
		                    System.out.print("Enter Account Number: ");
		                    accNo = sc.next();
		                    Account intAcc = accountManager.findAccount(accNo);
		                    if (intAcc != null) {
		                        System.out.println("Interest: " + intAcc.calculateInterest());
		                    } else {
		                        System.out.println("Account not found.");
		                    }
		                    break;

		                case 6:
		                    System.out.println("Total Accounts: " + Account.getAccountCount());
		                    break;

		                case 7:
		                    System.out.print("Enter Account Number: ");
		                    accNo = sc.next();
		                    Account balAcc = accountManager.findAccount(accNo);
		                    if (balAcc != null) {
		                        System.out.println("Balance: " + balAcc.getBalance());
		                    } else {
		                        System.out.println("Account not found.");
		                    }
		                    break;

		                case 8:
		                    System.out.println("Exiting...");
		                    break;

		                default:
		                    System.out.println("Invalid choice.");
		            }
		        } while (choice != 8);

		        sc.close();
	}

}

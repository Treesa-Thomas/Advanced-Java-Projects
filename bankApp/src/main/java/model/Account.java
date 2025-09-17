package model;

import util.Transaction;

public class Account extends BankAccount implements Transaction{
	
	    private double balance;
	    private static int accountCount = 0;
	    private final String BANK_NAME = "OpenAI Bank";

	    public Account(String accountNumber, String accountHolderName, double initialBalance) {
	        super(accountNumber, accountHolderName);
	        this.balance = initialBalance;
	        accountCount++;
	    }

	    // Encapsulation: getters & setters
	    public double getBalance() {
	        return balance;
	    }

	    public void setBalance(double balance) {
	        this.balance = balance;
	    }

	    // Transaction methods
	    @Override
	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Deposited: " + amount);
	        } else {
	            System.out.println("Invalid deposit amount.");
	        }
	    }

	    @Override
	    public void withdraw(double amount) {
	        if (amount > 0 && amount <= balance) {
	            balance -= amount;
	            System.out.println("Withdrawn: " + amount);
	        } else {
	            System.out.println("Invalid withdrawal amount.");
	        }
	    }

	    // Abstract method implementation
	    @Override
	    public double calculateInterest() {
	        double rate = 0.05; // 5% yearly
	        return balance * rate;
	    }

	    // Final method
	    public final String getBankName() {
	        return BANK_NAME;
	    }

	    // Static method
	    public static int getAccountCount() {
	        return accountCount;
	    }

	    public void displayAccountDetails() {
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Account Holder: " + accountHolderName);
	        System.out.println("Balance: " + balance);
	        System.out.println("Bank: " + BANK_NAME);
	    }

}

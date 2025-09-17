package model;

public abstract class BankAccount {
	    protected String accountNumber;
	    protected String accountHolderName;

	    public BankAccount(String accountNumber, String accountHolderName) {
	        this.accountNumber = accountNumber;
	        this.accountHolderName = accountHolderName;
	    }

	    public String getAccountNumber() {
	        return accountNumber;
	    }

	    public String getAccountHolderName() {
	        return accountHolderName;
	    }

	    // Abstract method to be implemented in child class
	    public abstract double calculateInterest();

}

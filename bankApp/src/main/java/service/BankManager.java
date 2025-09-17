package service;
import java.util.ArrayList;
import java.util.List;

import model.Account;
public class BankManager {
	
	    private List<Account> accounts;

	    public BankManager() {
	        accounts = new ArrayList<>();
	    }

	    public void addAccount(Account account) {
	        accounts.add(account);
	    }

	    public Account findAccount(String accountNumber) {
	        for (Account account : accounts) {
	            if (account.getAccountNumber().equals(accountNumber)) {
	                return account;
	            }
	        }
	        return null;
	    }

}

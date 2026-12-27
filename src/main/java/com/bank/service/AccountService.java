package com.bank.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import com.bank.entity.Account;
import com.bank.entity.TransactionHistory;

public interface AccountService {
	
	public void saveData(Account ac, Integer customer_id);
	
//	public List<Account> loginCheck(String username, String password);
	
	public List<Account> getAccountByCustomerId(Integer customerId);
	
	public Account getByAccNumber(long accountNumber);
	
	public Long generateAccountNumber();
	
	public void deleteByAccNo(long accountNumber);
	
//	public void updateByAccNo(long accountNumber, Account acc);
	

}

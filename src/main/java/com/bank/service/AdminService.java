package com.bank.service;

import java.util.List;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.entity.TransactionHistory;

public interface AdminService {

	public List<Customer> getAllCustomer();
	
	
	public List<Account> getAllAccount();
	
	public List<TransactionHistory> getAllTransactionHistory();
	
	public Long totalCustomer();
	
	
	public Long totalAccount();
	
//	// Update Customer Status
//	public void updateCustomerStatus(Integer customerId, String status);
//
//	// Update Account Status
//	public void updateAccountStatus(Long accountNumber, String status);
}

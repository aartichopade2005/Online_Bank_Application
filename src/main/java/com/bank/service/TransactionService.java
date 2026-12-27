package com.bank.service;

import java.util.List;

import com.bank.entity.TransactionHistory;

public interface TransactionService {

	public void depositAmount(Long accountId, double amount);
	
	public void withdrawalAmount(Long accountId, double amount);
	
	public List<TransactionHistory>  getAlldata(Long accountId);
	
	public List<TransactionHistory>  getTransactionHistoryByAccNo(Long accountNumber);
}

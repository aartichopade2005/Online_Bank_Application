package com.bank.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.entity.TransactionHistory;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.repository.TransactionRepository;

@Service
public class AccountServiceImpl implements AccountService ,CustomerService ,TransactionService , AdminService{

	AccountRepository ar;
	CustomerRepository cr;
	TransactionRepository tr;
	
	public AccountServiceImpl(AccountRepository ar,CustomerRepository cr,TransactionRepository tr)
	{
		this.ar = ar;
		this.cr = cr;
		this.tr = tr;
	}
	
	//  Cutomer Register 

	@Override
	public void saveData(Customer c) {
		
		cr.save(c);
	}



	@Override
	public void saveData(Account ac, Integer customer_id) {
		
		Customer cust = cr.findById(customer_id).get();
		
		ac.setCustomer(cust);
		
		ar.save(ac);
		
	}


	// Get Single Customer data after login from account

//	@Override         //
//	public List<Account> loginCheck(String username, String password) {
//		
//	Customer cust =	cr.findByUsernameAndPassword(username, password);
//	
//	List<Account> acc = ar.findByCustomer_Id(cust.getId());
//		return acc;
//	}
	
	// Get Single Customer data after login from Customer

	@Override
	public Customer loginCheck(String username, String password) {
		Customer cs = cr.findByUsernameAndPassword(username, password);
		return cs;
	}
	


	//Deposit Money

	@Override
	public void depositAmount(Long accountId, double amount) {
		
		// 1. Find account
		Account acc = ar.findById(accountId).get();
		
		// 2. Get existing balance
		
		double oldBalance = acc.getBalance();
		

	    // 3. Calculate new balance
		
		double newBalance = oldBalance + amount;
		
		 // 4. Update account balance
		
		acc.setBalance(newBalance);
		
		// 5. Create transaction history object
		TransactionHistory th = new TransactionHistory();
		
		th.setTransactionType("Deposit");
		th.setAmount(amount);
		th.setBalanceAfter(newBalance);
		th.setTransactionDate(LocalDate.now());
		th.setAccount(acc);
		
		  // 6. Save transaction history
		tr.save(th);

	    // 7. Save updated account
		ar.save(acc);
		
		
		
	}


	//Withdraw Money 

	@Override
	public void withdrawalAmount(Long accountId, double amount) {
		
		Account acc = ar.findById(accountId).get();
		
		double oldBalance = acc.getBalance();
		
		double newBalance = oldBalance - amount;
		
		acc.setBalance(newBalance);
		
		ar.save(acc);
		
		TransactionHistory th = new TransactionHistory();
		th.setAccount(acc);
		th.setTransactionType("Withdraw");
		th.setAmount(amount);
		th.setBalanceAfter(newBalance);
		th.setTransactionDate(LocalDate.now());
		
		tr.save(th);
	}


	//get perticular/one Customer transaction history by their accountId
	@Override
	public List<TransactionHistory>  getAlldata(Long accountId) {
		List<TransactionHistory>  th = tr.findByAccount_Id(accountId);
		return th;
	}


	//Get All Customer Data by Admin

	@Override
	public List<Customer> getAllCustomer() {
		
		List<Customer> listCust = cr.findAll();
		
		return listCust;
	}



	//Get All Account Data  by Admin
	@Override
	public List<Account> getAllAccount() {
		List<Account> listAcc =  (List<Account>)ar.findAll();
		
		return listAcc;
	}


	//Get All Transaction History Data by Admin

	@Override
	public List<TransactionHistory> getAllTransactionHistory() {
	 
		 List<TransactionHistory> list =  tr.findAll();
		 
		return list;
	}


	//Get Total Customer by Admin
	@Override
	public Long totalCustomer() {
		
		Long totalCustomer = cr.count();
		
		return totalCustomer;
	}


	//Get Total Customer Account by Admin
	@Override
	public Long totalAccount() {
		
		Long totalAcc =  ar.count();
		
		return totalAcc;
	}

	



	




}

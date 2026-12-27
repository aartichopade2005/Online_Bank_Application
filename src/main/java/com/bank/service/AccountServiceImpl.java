package com.bank.service;

import java.time.LocalDate;

import com.bank.service.EmailService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.entity.TransactionHistory;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountServiceImpl implements AccountService ,CustomerService ,TransactionService , AdminService{

	AccountRepository ar;
	CustomerRepository cr;
	TransactionRepository tr;
	EmailService emailService;
	
	public AccountServiceImpl(AccountRepository ar,CustomerRepository cr,TransactionRepository tr, EmailService emailService)
	{
		this.ar = ar;
		this.cr = cr;
		this.tr = tr;
		  this.emailService = emailService;
	}
	
	//  Cutomer Register 

	@Override
	public void saveData(Customer c) {

	    Customer savedCustomer = cr.save(c);

	    emailService.sendRegistrationEmail(savedCustomer.getEmail());
	}


	//// To Create Account 
	
	@Override
	public void saveData(Account ac, Integer customer_id) {
		
		 Customer cust = cr.findById(customer_id).get();
//		            .orElseThrow(() -> new RuntimeException("Customer Not Found"));

		    Long accountNumber = generateAccountNumber();

		    ac.setAccountNumber(accountNumber);

		    ac.setCustomer(cust);

		    ar.save(ac);
	}
	
	// to generate account number automatically
	@Override
	public Long generateAccountNumber() {
		
		Random random = new Random();

	    Long accountNumber;

	    do {
	        accountNumber = 1000000000L + random.nextInt(900000000);
	    }
	    while (ar.existsByAccountNumber(accountNumber));

	    return accountNumber;
		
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
	@Transactional
	public void depositAmount(Long accountNumber, double amount) {
		
		// 1. Find account
		Account acc = ar.findByAccountNumber(accountNumber);
		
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
	@Transactional
	public void withdrawalAmount(Long accountNumber, double amount) {
		
		Account acc = ar.findByAccountNumber(accountNumber);
		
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

	@Override
	public List<Account> getAccountByCustomerId(Integer customerId) {
		List<Account> acc =  ar.findByCustomer_Id(customerId);
		return acc;
	}

	@Override
	public Account getByAccNumber(long accountNumber) {
		
		Account acc = ar.findByAccountNumber(accountNumber);
		return acc;
	}

	@Override
	public Customer getByCustomerId(Integer customerId) {
		Customer cust = cr.findById(customerId).get();
		return cust;
	}

	@Override
	public List<TransactionHistory> getTransactionHistoryByAccNo(Long accountNumber) {

	    List<TransactionHistory> th =
	        tr.findByAccount_AccountNumber(accountNumber);

	    return th;
	}

	@Override
	@Transactional
	public void deleteByAccNo(long accountNumber) {
		
		ar.deleteByAccountNumber(accountNumber);
		
	}

	

	@Override
	public Customer upadteByCustomerId(Integer customerId, Customer cust) {
		
		Customer existingCust = cr.findById(customerId).get();
		existingCust.setFirstName(cust.getFirstName());
		existingCust.setLastName(cust.getLastName());
		existingCust.setAddress(cust.getAddress());
		existingCust.setContact(cust.getContact());
		existingCust.setDateOfBirth(cust.getDateOfBirth());
		existingCust.setEmail(cust.getEmail());
		existingCust.setGender(cust.getGender());
		existingCust.setImage(cust.getImage());
		return cr.save(existingCust);
	}

//	@Override
//	public void updateByAccNo(long accountNumber ,Account acc,Customer c) {
//		
//		Customerr exct=cr.findB
//		Account existingData = ar.findByAccountNumber(accountNumber);
//		existingData.se
//		existingData.setCustomer(get);
//		
//		
//	}
	
	
	


	



	




}

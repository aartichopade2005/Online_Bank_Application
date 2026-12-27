package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.entity.TransactionHistory;
import com.bank.service.AdminService;

@CrossOrigin("*")
@RestController
@RequestMapping("/admin")
public class AdminController {
	
	AdminService as;
	
	AdminController(AdminService as)
	{
		this.as = as;
	}
	
	//Get All Customer Data
	
	@GetMapping("/customer")
	public List<Customer> getAllCustomer()
	{
		List<Customer> listCust =  as.getAllCustomer();
		
		return listCust;
	}
	
	//Get All Account Data 
	
	@GetMapping("/account")             //here we get all cutomer, account,transactionhistory
	public List<Account> getAllAccount()
	{
		List<Account> listAcc = as .getAllAccount();
		
		return listAcc;
	}
	
	
	//Get All Transaction History Data 
	@GetMapping("/tansactionHistory")
	public List<TransactionHistory> getAllTransaction()
	{
		 List<TransactionHistory> list =  as.getAllTransactionHistory();
		 
		 return list;
	}
	
	//Get Total Customer 
	
	@GetMapping("/totalCutomer")
	public Long totalCustomer()
	{
		Long totalCust = as.totalCustomer();
		
		return totalCust;
	}
	
	//Get Total Customer Account 
	@GetMapping("/totalAccount")
	public Long totalAccount()
	{
		Long totalAcc = as.totalAccount();
		
		return totalAcc;
	}
	
	


}

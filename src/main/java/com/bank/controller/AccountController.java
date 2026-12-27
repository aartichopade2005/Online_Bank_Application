package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.TransactionHistory;
import com.bank.service.AccountService;

@CrossOrigin("*")
@RestController
@RequestMapping("/account")
public class AccountController {
	
	 AccountService ac ;
	
	public AccountController( AccountService ac )
	{
		this.ac= ac;
	}
	
	// To Create Account 
	@PostMapping("/{customer_id}")
	public String createAccount(@RequestBody Account acc, @PathVariable Integer customer_id)
	{
		ac.saveData(acc,customer_id);
		
		
		return "Account Create Successfully....!!";
	}
	
//	// Get Single Customer data after login 
//	
//	@GetMapping("/{username}/{password}")
//	public List<Account> getSingleCustomer(@PathVariable String username, @PathVariable String password)
//	{
//		List<Account> acc = ac.loginCheck(username, password);
//		return acc;
//	}
	
	
	@GetMapping("/{customerId}")
	public List<Account> getAccountData(@PathVariable Integer customerId )
	{
		List<Account> acc =ac.getAccountByCustomerId(customerId);
		
		return acc;
	}
	
	@GetMapping("/accNo/{accountNumber}")
	public Account getByAccNo(@PathVariable long accountNumber)
	{
		Account acc =  ac.getByAccNumber(accountNumber);
		
		return acc;
	}
	
	@DeleteMapping("/delete/{accountNumber}")
	public String deleteByAccNo(@PathVariable long accountNumber)
	{
		ac.deleteByAccNo(accountNumber);
		return "Account Delete Successfully...!!";
	}
	
	
//	@PutMapping("/update/{accountNumber}")
//	public String updateByAccNo(@PathVariable long accountNumber , @RequestBody Account acc)
//	{
//		ac.updateByAccNo(accountNumber, acc);
//		return "update Successfully...!!";
//	}
	

}

package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.TransactionHistory;
import com.bank.service.TransactionService;

@CrossOrigin("*")
@RestController
@RequestMapping("/TransactionHistory")
public class TransactionController {

	TransactionService ts;
	
	TransactionController(TransactionService ts)
	{
		this.ts = ts;
	}
	
	//Deposit Money
	
	@PostMapping("/deposit/{accountNumber}/{amount}")
	public String depositeMoney(@PathVariable Long accountNumber, @PathVariable double amount)
	{
		ts.depositAmount(accountNumber, amount);
		return "Money deposite Successfully....!!";
	}
	
	//Withdraw Money
	
	@PostMapping("/withdrawal/{accountNumber}/{amount}")
	public String withdrawalMoney(@PathVariable Long accountNumber, @PathVariable double amount)
	{
		ts.withdrawalAmount(accountNumber, amount);
	
		return "Withdrawal Money Successfully....!!";
	}
	
	//get perticular/one Customer transaction history by their accountId
	@GetMapping("/{accountId}")
	public List<TransactionHistory>  singleCustomerTransactionHistory(@PathVariable Long accountId )
	{
		List<TransactionHistory>  th = ts.getAlldata(accountId);
		
		return th;
	}
	
	
	//get perticular/one Customer transaction history by their accountNumber
		@GetMapping("/accNo/{accountNumber}")
		public List<TransactionHistory>  TransactionHistoryByAccNo(@PathVariable Long accountNumber )
		{
			List<TransactionHistory>  th = ts.getTransactionHistoryByAccNo(accountNumber);
			
			return th;
		}
	
	
	
	
}

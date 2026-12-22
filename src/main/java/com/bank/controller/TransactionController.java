package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.TransactionHistory;
import com.bank.service.TransactionService;

@RestController
@RequestMapping("/TransactionHistory")
public class TransactionController {

	TransactionService ts;
	
	TransactionController(TransactionService ts)
	{
		this.ts = ts;
	}
	
	//Deposit Money
	
	@PostMapping("/deposit/{accountId}/{amount}")
	public String depositeMoney(@PathVariable Long accountId, @PathVariable double amount)
	{
		ts.depositAmount(accountId, amount);
		return "Money deposite Successfully....!!";
	}
	
	//Withdraw Money
	
	@PostMapping("/withdrawal/{accountId}/{amount}")
	public String withdrawalMoney(@PathVariable Long accountId, @PathVariable double amount)
	{
		ts.withdrawalAmount(accountId, amount);
	
		return "Withdrawal Money Successfully....!!";
	}
	
	//get perticular/one Customer transaction history by their accountId
	@GetMapping("/{accountId}")
	public List<TransactionHistory>  singleCustomerTransactionHistory(@PathVariable Long accountId )
	{
		List<TransactionHistory>  th = ts.getAlldata(accountId);
		
		return th;
	}
	
	
	
	
}

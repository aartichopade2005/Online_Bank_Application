package com.bank.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TransactionHistory {
	
	    @Id 
	    @GeneratedValue(strategy = GenerationType.IDENTITY) 
	    private Long id; 
	 
	    @ManyToOne(fetch = FetchType.LAZY) 
	    @JoinColumn(name = "account_number", nullable = false) 
	    @JsonIgnore
	    private Account account; 
	 
	    private String  transactionType;   //Deposite or Withdraw 
	 
	    private double amount; 
	 
	    private double balanceAfter; 
	 
	    private LocalDate transactionDate;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Account getAccount() {
			return account;
		}

		public void setAccount(Account account) {
			this.account = account;
		}

		public String getTransactionType() {
			return transactionType;
		}

		public void setTransactionType(String transactionType) {
			this.transactionType = transactionType;
		}

		public double getAmount() {
			return amount;
		}

		public void setAmount(double amount) {
			this.amount = amount;
		}

		public double getBalanceAfter() {
			return balanceAfter;
		}

		public void setBalanceAfter(double balanceAfter) {
			this.balanceAfter = balanceAfter;
		}

		public LocalDate getTransactionDate() {
			return transactionDate;
		}

		public void setTransactionDate(LocalDate transactionDate) {
			this.transactionDate = transactionDate;
		}
	    
	    
	    
	    
	    
	    
	    
	    
	    

}


package com.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.TransactionHistory;

public interface TransactionRepository extends JpaRepository<TransactionHistory, Long>{

	public List<TransactionHistory> findByAccount_Id(Long accountId);
	
	List<TransactionHistory> findByAccount_AccountNumber(Long accountNumber);
}

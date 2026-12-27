package com.bank.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.bank.entity.Account;

public interface AccountRepository extends CrudRepository<Account, Long> {
	
	
	public List<Account> findByCustomer_Id(Integer customerId);
	
	public Account findByAccountNumber(long accountNumber);
	
	boolean existsByAccountNumber(Long accountNumber);
	
	public void deleteByAccountNumber(long accountNumber);

	
}

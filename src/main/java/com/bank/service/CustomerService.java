package com.bank.service;

import java.util.List;

import com.bank.entity.Account;
import com.bank.entity.Customer;

public interface CustomerService {

	public void saveData(Customer c);
	
	public Customer loginCheck(String username, String password);
}

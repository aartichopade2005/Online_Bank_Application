package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.service.CustomerService;

@CrossOrigin("*")
@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	CustomerService cs;
	
	CustomerController(CustomerService cs)
	{
		this.cs = cs;
	}
	
	
	//Customer Register
	
	@PostMapping
	public String register(@RequestBody Customer c)
	{
		System.out.println(c);
		cs.saveData(c);
		return "Data Added Successfully...!!";
	}
	
	// Get Single Customer data after login 
	
		@GetMapping("/{username}/{password}")
		public Customer getSingleCustomer(@PathVariable String username, @PathVariable String password)
		{
			Customer acc = cs.loginCheck(username, password);
			return acc;
		}
		
		@GetMapping("/{customerId}")
		public Customer getCustomerData(@PathVariable Integer customerId )
		{
			Customer cust =cs.getByCustomerId(customerId);
			
			return cust;
		}
		
		
		@PutMapping("/update/{id}")
		public String update(@PathVariable Integer id ,@RequestBody Customer cust )
		{
		
			cs.upadteByCustomerId(id, cust);
			return "Update Successfully...!!";
		}

}

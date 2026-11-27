package com.example.demowithbank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demowithbank.service.*;
import com.example.demowithbank.entity.*;
import java.util.*;

@RestController
public class AccountController {

	@Autowired
	AccountService as;
	
	@PostMapping("/addaccount")
	public Account get1(@RequestBody Account ac) {
		return as.createaccount(ac);
	}
	
	
	@GetMapping("/viewall")
	public List<Account> get2(){
		return as.getallaccount();
	}
	
	@GetMapping("/particularAC/{id}")
	public Account get3(@PathVariable int id) {
		return as.getpartaccount(id);
	}
	
	@PutMapping("/depositamount/{id}/{amount}")
	public Account get4(
	        @PathVariable int id,
	        @PathVariable double amount) {

	    return as.deposit(id, amount);
	}
	
	@PutMapping("/withdrawamount/{id}/{amount}")
	public Account get5(@PathVariable int id,@PathVariable double amount) {
		return as.withdraw(id, amount);
	}
	
}

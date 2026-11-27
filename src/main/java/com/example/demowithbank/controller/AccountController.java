package com.example.demowithbank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demowithbank.service.*;
import com.example.demowithbank.entity.*;
import java.util.*;

@RestController
public class AccountController {

	@Autowired
	private AccountService accountService;
	
	@PostMapping("/addaccount")
	public Account createAccount(@RequestBody Account ac) {
		return accountService.createaccount(ac);
	}
	
	@GetMapping("/viewall")
	public List<Account> getAllAccounts() {
		return accountService.getallaccount();
	}
	
	@GetMapping("/particularAC/{id}")
	public Account getAccountById(@PathVariable int id) {
		return accountService.getpartaccount(id);
	}
	
	@PutMapping("/depositamount/{id}/{amount}")
	public Account depositAmount(@PathVariable int id, @PathVariable double amount) {
		return accountService.deposit(id, amount);
	}
	
	@PutMapping("/withdrawamount/{id}/{amount}")
	public Account withdrawAmount(@PathVariable int id, @PathVariable double amount) {
		return accountService.withdraw(id, amount);
	}
	
}

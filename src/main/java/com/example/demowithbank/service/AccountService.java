package com.example.demowithbank.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demowithbank.entity.*;
import com.example.demowithbank.dao.*;

@Service
public class AccountService {
	
	@Autowired
	AccountRepo ar;
	@Autowired
	TransactionRepo tr;
	
	public Account createaccount(Account a) {
		return ar.save(a);
	}
	
	public List<Account> getallaccount(){
		return ar.findAll();
	}
	
	public Account getpartaccount(int id) {
		return ar.findById(id).orElse(null);
	}
	
	@Transactional
	public Account deposit(int id, double amount) {
		if (amount <= 0) {
			return null;
		}
		Account ac = ar.findById(id).orElse(null);
		if(ac != null) {
			ac.setBalance(ac.getBalance() + amount);
			Transaction t = new Transaction();
			t.setTransactiontype("DEPOSIT");
			t.setAmount(amount);
			t.setTransactiondate(LocalDateTime.now());
			t.setAccount(ac);
			tr.save(t);
			return ar.save(ac);
		}
		else {
			return null;
		}
	}
	
	@Transactional
	public Account withdraw(int id, double amount) {
		if (amount <= 0) {
			return null;
		}
		Account ac = ar.findById(id).orElse(null);
		if(ac != null && ac.getBalance() >= amount) {
			ac.setBalance(ac.getBalance() - amount);
			Transaction t = new Transaction();
			t.setTransactiontype("WITHDRAW");
			t.setAmount(amount);
			t.setTransactiondate(LocalDateTime.now());
			t.setAccount(ac);
			tr.save(t);
			return ar.save(ac);
		}
		else {
			return null;
		}
	}
}
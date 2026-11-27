package com.example.demowithbank.entity;

import java.time.*;

import jakarta.persistence.*;

@Entity
public class Transaction {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	String transactiontype;
	double amount;
	LocalDateTime transactiondate;
	
	@ManyToOne
	@JoinColumn(name="account_id")
	Account account;

	public Transaction() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Transaction(int id, String transactiontype, double amount, LocalDateTime transactiondate, Account account) {
		super();
		this.id = id;
		this.transactiontype = transactiontype;
		this.amount = amount;
		this.transactiondate = transactiondate;
		this.account = account;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTransactiontype() {
		return transactiontype;
	}

	public void setTransactiontype(String transactiontype) {
		this.transactiontype = transactiontype;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDateTime getTransactiondate() {
		return transactiondate;
	}

	public void setTransactiondate(LocalDateTime transactiondate) {
		this.transactiondate = transactiondate;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public void save(Transaction t) {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
} 

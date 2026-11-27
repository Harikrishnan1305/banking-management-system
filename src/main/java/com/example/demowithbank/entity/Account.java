package com.example.demowithbank.entity;

import jakarta.persistence.*;

@Entity
public class Account {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	String accNo;
	String accType;
	double balance;
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="customer_id")
	Customer cust;
	
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Account(String accNo, String accType, double balance, Customer cust) {
		super();  
		this.accNo = accNo;
		this.accType = accType;
		this.balance = balance;
		this.cust = cust;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public String getAccType() {
		return accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public Customer getCust() {
		return cust;
	}

	public void setCust(Customer cust) {
		this.cust = cust;
	}
	 
	  

//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}

}

package com.model;

public abstract class Account 
{
	protected String accountNumber;
	protected Customer customer;  //customer of type Customer
	protected double balance;
	public Account(String accountNumber, Customer customer, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.customer = customer;
		this.balance = balance;
	}

 void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", customer=" + customer + ", balance=" + balance + "]";
	}
	
	public void deposit(double amount)
	{
		balance+=amount;
	}
	
	public abstract boolean withdraw(double amount);
	
	

}

package com.model;

public class SavingsAccount extends Account
{
	private static final double MINIMUM_BALANCE=1000.00;
	public SavingsAccount(String accountnumber,Customer customer,double initialDeposit)
	{
		super(accountnumber, customer, initialDeposit);
	}

	@Override
	public boolean withdraw(double amount) {
		if(balance-amount>=MINIMUM_BALANCE)
		{
			balance-=amount;
			System.out.println(amount+" withdraw success");
			return true;
		}
		System.out.println("Sorry,Transaction failed due to insufficient balance");
		return false;
	}

}

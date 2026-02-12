package com.codegnan.model;

public class CurrentAccount extends Account{
	final double OVERDRAFTAMOUNT=-5000;

	public CurrentAccount(int id, String name, Customer customer, double balance) {
		super(id, name, customer, balance);
		
	}

	@Override
	public boolean withdraw(double amount) {
		if(balance-amount>=OVERDRAFTAMOUNT) {
			balance-=amount;
			return true;
		}
		return false;
	}

}

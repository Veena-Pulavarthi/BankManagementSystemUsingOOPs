package com.codegnan.service;

import java.util.HashMap;

import com.codegnan.model.Account;
import com.codegnan.model.CurrentAccount;
import com.codegnan.model.Customer;
import com.codegnan.model.SavingsAccount;

public class BankService {
	HashMap<Integer, Customer> customers=new HashMap<Integer,Customer>();
	HashMap<Integer, Account> accounts=new HashMap<Integer,Account>();

	public void createCustomer(int id, String name) {
		Customer customer=new Customer(id,name);
		customers.put(id, customer);
		System.out.println("Customer Objects created successfully....");
		
	}

	public void createAccount(int c_id, int ac_id, String name,String type, double balance) {
		if(customers.containsKey(c_id)) {
			if(type.equals("savings")) {
				Account account=new SavingsAccount(ac_id,name,customers.get(c_id), balance);
				accounts.put(ac_id, account);
				System.out.println("Savings Account Created Successfully");
			}
			else
			{
				if(type.equals("current")) {
					Account account=new CurrentAccount(ac_id,name,customers.get(c_id), balance);
					accounts.put(ac_id, account);
					System.out.println("Current Account Created Successfully");
				}
				else
				{
					System.out.println("invalid Account Type.....");
				}
			}
			
		}
		else
		{
			System.out.println("Invalid Customer Id....");
		}
		
		
	}

	public void deposit(int acc_no, double balance) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			account.deposit(balance);
			System.out.println("Amount Deposited Successfully... Current balance "+account.getBalance());
		}
		else
		{
			System.out.println("Invalid Account Number...");
		}
		
	}

	public void withdraw(int acc_no, double balance) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			boolean status=account.withdraw(balance);
			if(status) {
			System.out.println("WithDraw Successfully... Current balance "+account.getBalance());
			}
			else
			{
				System.out.println("Insufficient Balance");
			}
		}
		else
		{
			System.out.println("Invalid Account Number...");
		}
		
		
	}

	public void viewBalance(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			System.out.println("Current balance :: "+account.getBalance());
		}
		else
		{
			System.out.println("Invalid Account Number...");
		}
		
	}

	public void viewAccount(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			System.out.println("Account Details "+account);
		}
		else
		{
			System.out.println("Invalid Account Number...");
		}
		
	}

}

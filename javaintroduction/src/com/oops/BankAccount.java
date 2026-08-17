package com.oops;

import java.util.Scanner;

public class BankAccount {

	private String accountHolderName;
	private double accountBalance = 0;
	private long accountNumber;
	
	Scanner sc = new Scanner(System.in);
	public void setAccountHolderName(String name) {
		this.accountHolderName = name;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setDeposite() {
		double deposite;
		System.out.println("enter a deposite amount:");
		deposite = sc.nextDouble();
		this.accountBalance = accountBalance + deposite;
	}
	public void setWithdraw() {
		double withdraw;
		System.out.println("enter a withdaw amount:");
		withdraw = sc.nextDouble();
		this.accountBalance = accountBalance - withdraw;
	}
	public double getAccountBalance() {
		return accountBalance;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public long getAccountNumber() {
		return accountNumber;
	}

}

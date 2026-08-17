package com.javafunda;

import java.util.Scanner;

public class BankAccount {
	String accountNumber;
	String accountHolderName;
	double balance;
	

	BankAccount() {
		System.out.println("No arg constructor");
		this.balance = 0.0;
	}

	BankAccount(String accountNumber, String accountHolderName) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = 0.0;

	}

	BankAccount(String accountNumber, String accountHolderName, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;

	}

	double deposit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a deposite ammount:");
		double amount = sc.nextDouble();
		balance += amount;
		return balance;

	}

	double withdraw() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a withdraw amount:");
		double amount = sc.nextDouble();
		balance = balance - amount;
		return balance;

	}

	public static void main(String[] args) {
		BankAccount ba = new BankAccount();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a account Number:");
		String a = sc.next();
		System.out.println("Enter a Account Holder:");
		String s = sc.next();
		System.out.println("Enter a balance:");
		double d = sc.nextDouble();
		BankAccount ba1 = new BankAccount(a, s);
		System.out.println("Contructor with two arguements");
		System.out.println(ba1.accountNumber);
		System.out.println(ba1.accountHolderName);

		BankAccount ba2 = new BankAccount(a, s, d);
		System.out.println("Contructor with three arguements");
		System.out.println(ba2.accountNumber);
		System.out.println(ba2.accountHolderName);
		System.out.println(ba2.balance);

		double a1 = ba2.deposit();
		System.out.println(a1);

		double a2 = ba2.withdraw();
		System.out.println("After withdraw balance is:" + a2);

	}

}

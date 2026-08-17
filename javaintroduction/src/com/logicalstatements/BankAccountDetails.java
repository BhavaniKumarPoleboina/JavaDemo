package com.logicalstatements;

import java.util.*;

public class BankAccountDetails {
	int balance = 0;

	public static void main(String[] args) {
		BankAccountDetails bad = new BankAccountDetails();
		Scanner sc = new Scanner(System.in);
		String s = "";
		do {
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. Check Balance");
			System.out.println("4. Exit");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				bad.deposit();
				break;
			case 2:
				bad.withdraw();
				break;
			case 3:
				bad.checkBalance();
				break;
			case 4:
				System.out.println("Exsting..");
				break;
			default:
				System.out.println("Select a Valid Choice");
			}
			System.out.println("Enter an Y or N:");
			s = sc.next();
		} while (s.equalsIgnoreCase("y"));
	}

	void deposit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a how much amount you want deposite:");
		int amount = sc.nextInt();
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Amount Deposited Successfully");
		} else {
			System.out.println("Enter Valid amount");
		}
	}

	void withdraw() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an withdraw amount:");
		int withdraw = sc.nextInt();
		if (withdraw > 0 && withdraw <= balance) {
			balance = balance - withdraw;
			System.out.println("Amount Withdraw Successfully");
		} else {
			System.out.println("Insufficient Balance");
		}
	}

	void checkBalance() {
		System.out.println("Your current Balance is :" + balance);
	}

}
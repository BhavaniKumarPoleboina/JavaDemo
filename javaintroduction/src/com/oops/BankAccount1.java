package com.oops;

public class BankAccount1 {

	public static void main(String[] args) {
		BankAccount b = new BankAccount();
		b.setAccountHolderName("Bhavani kumar");
		b.setDeposite();
		b.setWithdraw();
		b.setAccountNumber(14004949994567L);
		
		System.out.println(b.getAccountHolderName());
		System.out.println(b.getAccountBalance());
		System.out.println(b.getAccountNumber());

	}

}

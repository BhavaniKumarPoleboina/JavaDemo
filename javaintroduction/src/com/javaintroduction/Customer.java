package com.javaintroduction;

public class Customer {

	// Instant variable
	int customerId;
	String customerName;

	static {
		System.out.println("Static Block");

	}

	{
		System.out.println("Instant Block");
	}
	// static variable
	static int customerPin;
	static String customerCity;
	static long adhar;

	public void Welcome() {
		System.out.println("Welcome");

	}

	void Vcube() {
		System.out.println("Thank you ");
	}

	public static void main(String[] args) {
		System.out.println("Customer Details");
		Customer c1 = new Customer();
		c1.Welcome();
		c1.Vcube();

		customerPin = 500070;
		customerCity = "Hyderabad";

		System.out.println(customerPin);
		System.out.println(customerCity);
		c1.customerId = 1;
		c1.customerName = "Bhavani Kumar";

		System.out.println(c1.customerId);
		System.out.println(c1.customerName);

	}

}

package com.oops;

import java.util.Scanner;

public class Loan {
	Scanner sc = new Scanner(System.in);

	int cibilScore() {
		System.out.println("Enter a Your Cibil Score:");
		int cibil = sc.nextInt();
		return cibil;
	}

	double getCustSalary() {
		System.out.println("Can u Please enter a your salary:");
		double sal = sc.nextDouble();
		return sal;
	}

	double getROI() {
		double roi = 9.5;
		return roi;
	}

	String getAddressDetails() {
		sc.nextLine();
		System.out.println("can u please enter your Address:");
		
		System.out.println("Enter Flat number: ");
		String flatno = sc.nextLine();
		System.out.println("Enter plot number: ");
		String plotno = sc.nextLine();
		System.out.println("Enter Street Name: ");
		String street = sc.nextLine();
		System.out.println("Enter City : ");
		String city = sc.nextLine();
		System.out.println("Enter pincode number: ");
		int pincode = sc.nextInt();

		String address = "Flat number : " + flatno + " Plot number :" + plotno + " Street name :" + street
				+ " City Name : " + city + "pincode :" + pincode;
		return address;
	}

}

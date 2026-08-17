package com.oops;

import java.util.Scanner;

public class EmployeeAssign {
	String name;
	int employeeId;
	String address;
	String email;
	long phoneNumber;
	Scanner sc = new Scanner(System.in);

	void basicInfo() {
		System.out.println("Enter a name:");
		name = sc.nextLine();

		System.out.println("Enter a employId:");
		employeeId = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter a address:");
		address = sc.nextLine();
		System.out.println("Enter a Email:");
		email = sc.nextLine();
		System.out.println("Enter a PhoneNumber:");
		phoneNumber = sc.nextLong();

	}

}

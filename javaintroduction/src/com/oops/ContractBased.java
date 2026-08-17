package com.oops;

import java.util.Scanner;

public class ContractBased extends EmployeeAssign{
	Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		ContractBased e=new ContractBased();
		e.basicInfo();

		String dep = e.department();
		double sal = e.salary();
		int hours = e.workHours();
		e.displayInfo(dep, sal, hours);


	}

	String department() {
		System.out.println("Enter a Department:");
		return sc.nextLine();
	}

	double salary() {
		System.out.println("Enter a salary:");
		return sc.nextDouble();

	}

	int workHours() {
		System.out.println("Enter a working hours:");
		int sal = sc.nextInt();
		return sal;
	}

	void displayInfo(String department, double salary, int hours) {
		System.out.println("\nEmployee Contract Based Details:");
		System.out.println("Name: " + name);
		System.out.println("Employee ID: " + employeeId);
		System.out.println("Address: " + address);
		System.out.println("Email: " + email);
		System.out.println("PhoneNumber:" + phoneNumber);
		System.out.println("Department: " + department);
		System.out.println("Salary:" + salary);
		System.out.println("Working hours:" + hours);
	}
}

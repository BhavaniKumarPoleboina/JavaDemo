package com.oops;

import java.util.Scanner;

public class EmpFullTime extends EmployeeAssign {

	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		EmpFullTime e = new EmpFullTime();
		e.basicInfo();
		String dep = e.department();
		double sal = e.salary();
		double bonus = e.bonus();
		int hours = e.workHours();
		double total = sal + bonus;

		e.displayInfo(dep, total, hours);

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
		return sc.nextInt();
	}

	double bonus() {
		System.out.println("Enter a salary Bonus:");
		return sc.nextDouble();
	}

	void displayInfo(String department, double total, int hours) {
		System.out.println("\nEmployee Full-Time Details:");
		System.out.println("Name: " + name);
		System.out.println("Employee ID: " + employeeId);
		System.out.println("Address: " + address);
		System.out.println("Email: " + email);
		System.out.println("PhoneNumber:" + phoneNumber);
		System.out.println("Department: " + department);
		System.out.println("Salary:" + total);
		System.out.println("Working hours:" + hours);
	}
}

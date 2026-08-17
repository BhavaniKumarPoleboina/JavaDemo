package com.logicalstatements;

import java.util.Scanner;

public class TestCricket {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a jersey No:");
		int jNo = sc.nextInt();

		switch (jNo) {

		case 1:
			System.out.println("KL Rahul");
			break;
		case 7:
			System.out.println("MS Dhoni");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			break;
		case 10:
			System.out.println("Sachin Tendhulkar");
			break;
		case 8:
			System.out.println("Ravindra Jadeja");
			break;

		case 93:
			System.out.println("Bumrah");
			break;
		default:
			System.out.println("Invalid jerseyNo");

		}

	}

}

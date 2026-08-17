package com.logicalstatements;

import java.util.Scanner;

public class AssignLSDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		int s = sc.nextInt();

		if (s < 0) {
			System.out.println("Given number is invalid");
		} else if (s % 2 != 0) {
			System.out.println("Odd Number");
			
			if (s >= 1 && s <= 10) {
				System.out.println("given number is available within range");
				int count = 0;
				for (int i = 1; i <= s; i++) {
					if (s % i == 0) {
						count++;
					}
				}
				if (count == 1 || count > 2) {
					System.out.println("Given number is not prime");
				} else {
					System.out.println("Given number is prime");
				}
			} else {
				System.out.println("Given number is not available within range");
			}
		} else {
			System.out.println("Even Number");
		}

	}

}

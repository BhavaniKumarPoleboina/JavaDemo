package com.logicalstatements;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		// Close the scanner
		int a = isPerfect(num);

		if (num == a) {
			System.out.println(num + " is a perfect number.");
		} else {
			System.out.println(num + " is not a perfect number.");
		}
	}

	static int isPerfect(int n) {
		int sum = 0;
		if (n == 0) {
			System.out.println("Invalid");
		} else {

			for (int i = 1; i <= n / 2; i++) { // Check up to n/2, as divisors repeat after that
				if (n % i == 0) {
					sum += i;
				}
			}
		}
		return sum; // Return whether the number is perfect
	}
}

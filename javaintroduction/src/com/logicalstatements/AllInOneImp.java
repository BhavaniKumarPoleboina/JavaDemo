package com.logicalstatements;

import java.util.Scanner;

public class AllInOneImp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		boolean pal = isPalindrome(num);
		if (pal) {
			System.out.println("Given number is an palindrome");
		} else {
			System.out.println("Given number is not an palindrome");
		}

		boolean status = isArmstrong(num);
		if (status) {
			System.out.println("Given number is an armstrong");
		} else {
			System.out.println("Given number is not an armstrong");
		}

		boolean status1 = isPerfectNumber(num);
		if (status1) {
			System.out.println("Given number is perfect number");
		} else {
			System.out.println("Given number is not perfect number");
		}
	}

	static boolean isPalindrome(int n) {
		boolean status = false;
		int sum = 0;
		int r = 0, temp = n;
		while (n != 0) {
			r = n % 10;
			sum = (sum * 10) + r;
			n = n / 10;
		}
		if (temp == sum) {
			status = true;
		}
		return status;

	}

	static boolean isArmstrong(int n) {
		boolean status = false;
		int temp = n, count = 0, r = 0, sum = 0;
		while (temp != 0) {
			temp = temp / 10;
			count++;

		}
		temp = n;
		while (temp != 0) {
			r = temp % 10;
			sum = sum + (int) Math.pow(r, count);
			temp = temp / 10;
		}
		if (n == sum) {
			status = true;
		}
		return status;
	}

	static boolean isPerfectNumber(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}

		}
		if (n == sum) {
			status = true;
		}
		return status;
	}

}

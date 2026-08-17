package com.logicalstatements;

import java.util.Scanner;


//palindrome means that reverse number and original number is same then it is said to be palindrome 
// if not same then it is said to be not palindrome
//ex:131  --- is palindrome        132---not palindrome
public class PalindromeNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();

		boolean status = isPalindrome(n);
		if (status) {
			System.out.println(n + " is palindrome Number");
		} else {
			System.out.println(n + " is not a palindrome number");
		}

	}

	static boolean isPalindrome(int num) {
		boolean status = false;

		int temp = num;
		int r = 0;
		int sum = 0;

		while (num != 0) {
			r = num % 10;
			sum = (sum * 10) + r;
			num = num / 10;
		}
		if (temp == sum) {
			status = true;
		}
		return status;
	}

}

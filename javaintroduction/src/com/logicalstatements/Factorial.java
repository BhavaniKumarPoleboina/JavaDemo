package com.logicalstatements;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		int n1 = findFactorial(num);
		System.out.println("Factorial of the Given Number:" + n1);
		int sum2 = normalMethodFactorial(num);
		System.out.println("Factorial:" + sum2);

	}
     // factorial using recursion
	static int findFactorial(int n) {
		if (n == 0) {
			return 1;
		} else {
			return n * findFactorial(n - 1);
		}
	}

	static int normalMethodFactorial(int num) {
		int sum1 = 1;
		for (int i = num; i >= 1; i--) {
			sum1=sum1 * i;
		}
		return sum1;

	}

}

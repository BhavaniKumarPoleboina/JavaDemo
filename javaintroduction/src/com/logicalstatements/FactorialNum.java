package com.logicalstatements;

import java.util.Scanner;

public class FactorialNum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int arr = sc.nextInt();

		int fact = 1;
		int a;
		while (arr != 0) {
			a = arr % 10;
			for (int j = 1; j <= a; j++) {
				fact = fact * j;
			}
			System.out.println(a + " :" + fact);
			fact = 1;
			arr /= 10;
		}

	}

}

package com.logicalstatements;

import java.util.Scanner;

//Factor of the given number

public class Factors {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		findFactors(num);
	}

	static void findFactors(int num) {

		if (num == 0) {
			System.out.println("Invalid Number");

		} else {
			System.out.print("Factors:");
			for (int i = 1; i <= num; i++) {
				if(num%i==0) {
				System.out.print(i + " ");
			}
		}

	}
	}
}


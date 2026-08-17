package com.logicalstatements;
import java.util.Scanner;

public class PrimeRange {
	
	public static void main(String[] args) {
		PrimeRange p = new PrimeRange();
		p.isPrime();
	}
	void isPrime() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a First Number:");
		int a = sc.nextInt();
		System.out.println("Enter a second number:");
		int b = sc.nextInt();
		int count = 0;
		for (int i = a; i < b; i++) {
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.print(i + " ");
			}
			count = 0;
		}
	}
}

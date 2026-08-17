package com.logicalstatements;

import java.util.Scanner;

public class Currency {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an amount:");
		int amount = sc.nextInt();
		int a[] = { 500, 200, 100, 50, 20, 10, 5, 1 };
		int quo = 0;

		for (int i = 0; i < a.length; i++) {
			if (amount != 0) {
				quo = amount / a[i];
				amount = amount % a[i];
				System.out.println(a[i] + ":" + quo);
			}

		}

	}

}

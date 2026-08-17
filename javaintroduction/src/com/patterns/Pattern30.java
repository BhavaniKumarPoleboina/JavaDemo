package com.patterns;

import java.util.Scanner;

public class Pattern30 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		for (int i = 1; i <= a; i++) {
			int current = i;
			for (int j = 1; j <= i; j++) {
				System.out.print(current + " ");
				current += (a - j);
			}
			System.out.println();

		}

	}

}

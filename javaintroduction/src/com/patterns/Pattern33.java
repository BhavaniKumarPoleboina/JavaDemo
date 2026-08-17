package com.patterns;

import java.util.Scanner;

public class Pattern33 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			// Print leading spaces for alignment
			for (int j = n; j > i; j--) {
				System.out.print(" ");
			}

			// Print decreasing numbers from i to 1
			for (int k = i; k >= 1; k--) {
				System.out.print(k);
			}

			// Print increasing numbers from 2 to i
			for (int m = 2; m <= i; m++) {
				System.out.print(m);
			}

			System.out.println(); // Move to the next row
		}

	}

}

package com.patterns;

import java.util.Scanner;

public class Pattern32 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			for (int j = n - 1; j >= i; j--) {
				System.out.print(" ");
			}

			for (int k = 1; k <= i; k++) {
				System.out.print(k + "");
			}
			for (int m = i - 1; m >= 1; m--) {
				System.out.print(m + "");
			}

			System.out.println();
		}

	}

}

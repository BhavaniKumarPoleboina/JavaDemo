package com.patterns;

public class Assignment2Letter {

	public static void main(String[] args) {
		char ch = 'A';
		int n = 4;
		for (int i = 1; i <= n; i++) {
			for (int j = n - 1; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(ch + " ");
				ch++;
			}
			System.out.println();
		}
	}
}

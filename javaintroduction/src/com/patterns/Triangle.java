package com.patterns;

public class Triangle {

	public static void main(String[] args) {

		int a = 6;
		for (int i = 0; i < a; i++) {
			for (int j = a - i; j > 1; j--) {
				System.out.print(" ");
			}
			for (int k = 0; k <= i; k++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}

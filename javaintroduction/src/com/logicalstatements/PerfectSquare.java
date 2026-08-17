package com.logicalstatements;

public class PerfectSquare {

	public static void main(String[] args) {
		int a = 3, b = 4;
		int c = a * a + b * b;
		for (int i = 1; i < c; i++) {

			if (i * i == c) {
				System.out.println("Perfect square number");
				break;
			}

		}

	}

}

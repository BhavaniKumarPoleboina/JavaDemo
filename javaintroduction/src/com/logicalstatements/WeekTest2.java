package com.logicalstatements;

public class WeekTest2 {

	public static void main(String[] args) {
		int n = 4;
		for (int i = 1; i <= n; i++) {
			// this is for left triangle
			for (int j = 1; j <= i; j++) {
				System.out.print("*" + " ");
			}
			// spaces
			for (int k = 1; k <= (n - i) * 2; k++) {
				System.out.print(" ");

			}

			for (int l = 1; l <= i; l++) {
				System.out.print("*" + " ");
			}
			System.out.println();
		}

	}

}

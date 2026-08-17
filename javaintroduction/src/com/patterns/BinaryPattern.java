package com.patterns;

public class BinaryPattern {

	public static void main(String[] args) {
		int n = 4;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				if ((i == j) || (i + j == 4) || (i + j == 6)) {
					System.out.print("1" + " ");

				} else {
					System.out.print("0" + " ");
				}
			}
			System.out.println();
		}

	}

}

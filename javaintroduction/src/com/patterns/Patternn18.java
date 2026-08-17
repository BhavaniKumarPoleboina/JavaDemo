package com.patterns;

public class Patternn18 {

	
	public static void main(String[] args) {

		int s = 5;
		for (int i = 1; i <= s; i++) {
			for (int j = s - 1; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i = 1; i <= s; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(" ");
			}
			for (int k = s - 1; k >= i; k--) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}

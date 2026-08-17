package com.patterns;

public class Assign2Patterns2 {

	public static void main(String[] args) {
		int size = 4;

		for (int i = 1; i <= size; i++) {
			// Left
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}

			// Spaces
			for (int j = i; j < size; j++) {
				System.out.print(" ");
			}
			for (int j = i; j < size; j++) {
				System.out.print(" ");
			}

			// Right
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}

			System.out.println();
		}
	}

}

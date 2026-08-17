package com.patterns;

import java.util.Scanner;

public class Wings {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size:");
		int size = sc.nextInt();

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
		// lower

		for (int i = 1; i < size; i++) {
			// Left
			for (int j = size - i; j >= 1; j--) {
				System.out.print("*");
			}

			// Spaces
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}

			// Right
			for (int j = size - i; j >= 1; j--) {
				System.out.print("*");
			}

			System.out.println(); 
	}

}
}

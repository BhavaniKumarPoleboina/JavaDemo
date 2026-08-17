package com.patterns;

import java.util.Scanner;

public class SeriesPattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Size:");
		int n = sc.nextInt();
		int count = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			for (int k = 0; k < n - i; k++) {
				count++;
				if (count > 9 && count % 2 == 0) {
					System.out.print(" " + 0);
				} else if (count > 9 && count % 2 != 0) {
					System.out.print(" " + 9);
				} else {
					System.out.print(" " + count);
				}

			}

			System.out.println();
		}

	}

}

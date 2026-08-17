package com.array;

import java.util.Scanner;

public class MinAndMax {

	public static void main(String[] args) {
		// int[] a = { 10, 19, -10, 350, 100, 58, -89, 78 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of an array:");
		int n = sc.nextInt();
		int[] a = new int[n];

		for (int i = 0; i < a.length; i++) {
			System.out.println("Enter a element of an array:");
			a[i] = sc.nextInt();
		}
		int min = a[0];
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}

		for (int i = 0; i < a.length; i++) {
			if (a[i] < min)
				min = a[i];
			else if (a[i] > max)
				max = a[i];

		}
		System.out.println("\nMinimum number form an array:" + min);
		System.out.println("Maximum number from an array:" + max);
	}

}

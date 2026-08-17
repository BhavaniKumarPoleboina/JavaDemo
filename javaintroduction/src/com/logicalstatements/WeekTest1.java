package com.logicalstatements;

import java.util.Scanner;

public class WeekTest1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int count = 1;
		int[][] arr = new int[n][n];

		for (int i = 0; i < arr.length; i++) {
			if (i == 1)  {
				for (int j = arr.length - 1; j >= 0; j--) {
					arr[i][j] = count++;
				}
			} else {
				for (int k = 0; k < arr.length; k++) {
					arr[i][k] = count++;
				}

			}
			// System.out.println();
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

	}

}

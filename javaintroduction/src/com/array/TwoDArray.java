package com.array;

import java.util.Scanner;

public class TwoDArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a row size:");
		int row = sc.nextInt();
		System.out.println("Enter a column size:");
		int col = sc.nextInt();
		int[][] t = new int[row][col];

		for (int i = 0; i < t.length; i++) {
			for (int j = 0; j < t[i].length; j++) {
				System.out.println("Enter a element" + i + " row" + j + "column:");
				t[i][j] = sc.nextInt();
			}
			System.out.println();
		}
		// System.out.println();
		for (int i = 0; i < t.length; i++) {
			for (int j = 0; j < t[i].length; j++) {
				System.out.print(t[i][j] + " ");
			}
			System.out.println();

		}

	}
}
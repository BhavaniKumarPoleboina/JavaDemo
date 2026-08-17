package com.logicalstatements;

import java.util.Scanner;

public class DecToBin {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		binaryCode(num);

	}

	static void binaryCode(int n) {
		int r = 0, i = 0;
		int[] b = new int[10];

		while (n > 0) {
			r = n % 2;
			n = n / 2;
			b[i] = r;
			i++;
		}
		for (int j = i - 1; j >= 0; j--) {
			System.out.print(b[j] + " ");
		}
	}
}

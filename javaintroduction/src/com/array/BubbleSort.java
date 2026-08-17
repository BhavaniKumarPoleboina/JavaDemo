package com.array;

import java.util.Scanner;

public class BubbleSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of the array:");
		int c = sc.nextInt();
		int[] a = new int[c];
		System.out.println("Enter an array element:");
		for (int i = 0; i < c; i++) {

			a[i] = sc.nextInt();
		}
		System.out.print("Before sorting:");
		for (int i = 0; i < c; i++) {
			System.out.print(a[i] + " ");
		}

		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			int flag = 0;
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j] > a[j + 1]) {
					temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					flag = 1;
				}

			}
			if (flag == 0)
				break;
		}


		System.out.print("\nAfter sorting:");
		for (int a1 : a) {
			System.out.print(a1 + " ");
		}
	}
}

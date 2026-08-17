package com.array;

public class ArraySort {

	public static void main(String[] args) {
		int[] n = { 10, -10, 66, 19, -11, 99, 844, 89, 44 };
		int temp;
		System.out.print("original array:");
		for (int i = 0; i < n.length; i++) {
			System.out.print(n[i] + " ");
		}
		System.out.print("\nReserve Array:");
		for (int i = n.length - 1; i >= 0; i--) {
			System.out.print(n[i] + " ");

		}
		for (int i = 0; i < n.length; i++) {
			for (int j = i + 1; j < n.length; j++) {
				if (n[i] > n[j]) {
					temp = n[i];
					n[i] = n[j];
					n[j] = temp;
				}
			}
		}
		System.out.print("\nsorting an array:");
		for (int i = 0; i < n.length; i++) {
			System.out.print(n[i] + " ");
		}
	}

}

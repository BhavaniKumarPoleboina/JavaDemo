package com.array;

public class Even1 {
	

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		int[] even=new int[a.length];

		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				even[i]= a[i];

			} else {
				System.out.println("odd" + a[i]);
			}
		}
		for (int i = 0; i < even.length; i++) {
			System.out.print(even[i] + " ");
		}
	}
}

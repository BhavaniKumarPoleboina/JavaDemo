package com.array;

public class RightRotate {

	public static void main(String[] args) {
		int a[] = { 12, 3, 4, 5, 6, 1 };
		int last = a.length - 1;
		for (int j = 0; j <= a.length - 1; j++) {
			System.out.print(a[j] + " ");
		}

		for (int i = 0; i < 1; i++) {
			last = a[a.length - 1];
			for (int n = a.length - 1; n > 0; n--) {
				a[n] = a[n - 1];
			}
			a[0] = last;
		}
		System.out.println("\n Rotate array:");
		for (int j = 0; j < a.length; j++) {
			System.out.print(a[j] + " ");
		}
	}

}

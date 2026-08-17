package com.array;

public class Even2 {

	public static void main(String[] args) {
		System.out.print("Even Numbers:");
		for (int i = 0; i < 100; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.print("\nOdd Numbers:");
		for (int i = 0; i < 100; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}
		}
	}

}

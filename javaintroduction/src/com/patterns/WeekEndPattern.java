package com.patterns;

public class WeekEndPattern {

	public static void main(String[] args) {

		int a = 2;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print(a + " ");
			}
			a++;
			System.out.println();
		}
		int m = 3;
		for (int i = 0; i < 2; i++) {
			for (int j = 2; j > i; j--) {
				System.out.print(m + " ");
			}
			m--;
			System.out.println();
		}

	}

}

package com.patterns;

public class ZeroNumbers {

	public static void main(String[] args) {
		int n = 10;
		int count = 10;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n - i; j++) {
				System.out.print(0 + " ");
			}
			System.out.println(n-i);
			System.out.println();
		}

	}

}

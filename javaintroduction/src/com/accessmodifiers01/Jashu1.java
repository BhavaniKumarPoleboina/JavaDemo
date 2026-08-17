package com.accessmodifiers01;

public class Jashu1 {

	public static void main(String[] args) {
		int[] a = { 3, 4, 2, 5, 66, 77, 6,67};
		int first = a[0];
		int second = a[0];
		int n=a.length;
		for (int i = 1; i < n; i++) {
			if (first < a[i]) {
				first = second;
				second = a[i];
			} else if (second > a[i]) {
				second = a[i];
			}
			
		}
		System.out.println(second);

	}

}

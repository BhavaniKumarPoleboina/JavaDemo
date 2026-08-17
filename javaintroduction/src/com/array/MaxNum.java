package com.array;

public class MaxNum {

	public static void main(String[] args) {
		int[] a = { 12, 12, 19, 122, 11111 };
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max)
				max = a[i];
		}
		System.out.println("Maxelement:" + max);

	}

}

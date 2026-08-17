package com.array;

public class EvnOdd {

	public static void main(String[] args) {
		int[] arr = { 10, 34, 11, 18, 16, 20, 17 };
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(arr[i] + "-->" + "even");
			} else {
				System.out.println(arr[i] + "-->" + "odd");
			}
		}

	}
	
}

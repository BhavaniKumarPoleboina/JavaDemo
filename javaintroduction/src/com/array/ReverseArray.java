package com.array;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr = { 13, 23, 133, 144, 111, 33, 11, 111, 1 };

		System.out.print("Original Array:");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
        System.out.println();
		System.out.print("Reversed Array:");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}

}

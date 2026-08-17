package com.array;

public class SmallestElementArray {

	public static void main(String[] args) {
		int[] arr = { 23, 3, 4, 555, 67, 88, 1 };
		int smallest = arr[0];
		
		for (int num : arr) {
			if (num < smallest) 
				smallest = num;
		}

		System.out.println("Smallest Element:" + smallest);
	}

}

package com.array;

public class ArrayCommon {

	public static void main(String[] args) {
		int[] arr1 = {1, 2, 3, 5};
        int[] arr2 = {1, 2, 3, 4};
        
        // Loop through both arrays and find matching elements
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) { // corrected j condition
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr2[j] + " ");
                }
            }
        }
        
	}

}

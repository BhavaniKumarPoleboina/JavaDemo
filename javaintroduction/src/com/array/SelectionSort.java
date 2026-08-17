package com.array;

public class SelectionSort {
	
	//selection sort

	public static void main(String[] args) {
		int[] arr = { 65, 4, 1, 45, 66, 22, 3 };

		for (int i = 0; i < arr.length; i++) {
			int min = i;//min=0
			int temp = 0;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {//4<65   min=1 1<65 min=2 45<1 false 
					min = j;            // 66<1 false 
				}
			}
			temp = arr[i]; //temp=65
			arr[i] = arr[min]; //a[i]=1
			arr[min] = temp;//arr[min]=65
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}

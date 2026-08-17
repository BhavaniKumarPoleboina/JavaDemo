package com.java8;

import java.util.Scanner;

interface LambdaArray {
	int total(int m[]);
}

public class LambdaDemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of Array:");
		int size = sc.nextInt();

		int[] arr = new int[size];
		for (int i = 0; i < size; i++) {
			System.out.println("Enter " + i + " Number:");
			arr[i] = sc.nextInt();
		}
		LambdaArray la = (int[] arr1) -> {
			int sum1 = 0;
			for (int a1 : arr1) {
				sum1 += a1;
			}
			return sum1;
		};

		System.out.println("Total array Numbers:" + la.total(arr));

		int[][] a2 = { { 33, 455 }, { 344, 555 } };
		for (int[] a3 : a2) {
			for (int i = 0; i < a3.length; i++) {
				System.out.print(a3[i] + " ");
			}
			System.out.println();
			
		
		}
	}

	

	

}

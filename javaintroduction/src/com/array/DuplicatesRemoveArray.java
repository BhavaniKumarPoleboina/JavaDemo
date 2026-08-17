package com.array;

import java.util.Scanner;

public class DuplicatesRemoveArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Array Size:");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("Enter an Array Element:");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();

		}

		System.out.print("After removing the Duplicates:");
		for (int i = 0; i < arr.length; i++) {
			boolean status = true;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					status = false;
					break;
				}
			}

			if (status == true) {
				System.out.print(arr[i] + " ");
			}
		}

	}

}

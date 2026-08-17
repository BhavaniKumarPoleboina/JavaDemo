package com.array;

import java.util.Scanner;

public class DuplicatesArray {

	public static void main(String[] args) {
		// int[] a= {5,3,1,5,6,7,4,1};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size:");
		int a = sc.nextInt();
		int[] p = new int[a];
		System.out.println("Enter a Elements:");
		for (int i = 0; i < p.length; i++) {
			p[i] = sc.nextInt();
		}
		System.out.println("Duplicates elements:");
		for (int i = 0; i < p.length; i++) {
			for (int j = i + 1; j < p.length; j++) {
				if (p[i] == p[j]) {
					System.out.print(p[j] + " ");
				}
			}
		}
	}

}

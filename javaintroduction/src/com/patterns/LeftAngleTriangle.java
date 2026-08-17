package com.patterns;

import java.util.Scanner;

public class LeftAngleTriangle {

	public static void main(String[] args) {
        char ch='A';
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size:");
		int size = sc.nextInt();
		for (int i = 1; i <= size; i++) {
			for (int j = size - 1; j >= i; j--) {
				System.out.print(" ");
				

			}
			for (int k = 1; k <= i; k++) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}

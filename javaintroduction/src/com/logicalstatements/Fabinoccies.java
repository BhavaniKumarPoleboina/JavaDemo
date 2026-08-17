package com.logicalstatements;

import java.util.Scanner;

public class Fabinoccies {

	public static void main(String[] args) {
		int a = 0;
		int b = 1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int d=sc.nextInt();

		int c;
		System.out.print(a + " ");
		System.out.print(b + " ");
		for (int i = 2; i <d; i++) {
			c = a + b;
			System.out.print(c + " ");
			a = b;
			b = c;

		}

	}

}

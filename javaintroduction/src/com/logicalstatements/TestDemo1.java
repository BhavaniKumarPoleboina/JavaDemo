package com.logicalstatements;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an A value:");
		int a = sc.nextInt();
		System.out.println("Enter an B value:");
		int b = sc.nextInt();

		if (a > b) {
			System.out.println("A is big!!");
		} else {
			System.out.println("B is big");
		}

	}

}

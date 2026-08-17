package com.array;

import java.util.Scanner;

public class TestDemoArray2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of array:");
		int n = sc.nextInt();
		float[] studentHeights = new float[n];
		//int[] a=new int[4];

		for (int i = 0; i < studentHeights.length; i++) {
			System.out.println("Enter a height of the" + i + " Student:");
			studentHeights[i] = sc.nextFloat();
			System.out.print(studentHeights[i] + " ");
		}
		System.out.print("Heights of the students:");
		for (int i = 0; i < studentHeights.length; i++) {
			System.out.print(studentHeights[i] + " ");
		}

	}

}

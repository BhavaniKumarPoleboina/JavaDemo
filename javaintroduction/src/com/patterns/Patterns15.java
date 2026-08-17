package com.patterns;

import java.util.Scanner;

/*
  
  *   
  *   
******
  *   
  *   
  *
  
*/

public class Patterns15 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an Size:");
		int s = sc.nextInt();
		for (int i = 1; i <= s; i++) {
			for (int j = 1; j <= s; j++) {
				if (i == s / 2 || j == s / 2) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}

}

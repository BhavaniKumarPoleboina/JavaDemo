package com.patterns;

/*
1
23
456
78910 
*/

public class Patterns20 {

	public static void main(String[] args) {
		int num = 0;
		for (int i = 1; i <= 4; i++) {

			for (int j = 1; j <= i; j++) {
				num++;
				System.out.print(num+" ");

			}

			System.out.println();
		}

	}

}

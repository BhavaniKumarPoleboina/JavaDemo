package com.patterns;

public class Pattern24 {

	public static void main(String[] args) {

		char ch = 'A';
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= i; j++) {
			   
				System.out.print(j + " ");
			}
			for (int k = i; k <5; k++) {
				System.out.print(ch+ " ");
				ch++;

			}
		
			System.out.println();
			
		}
	}

}

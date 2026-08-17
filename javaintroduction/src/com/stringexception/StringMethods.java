package com.stringexception;

import java.util.Scanner;

public class StringMethods {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String s = sc.nextLine();
		s=s.trim();
		System.out.println(s);

		String[] s1 = s.split("\\s");

		String rev = "";
		for (String s4 : s1) {
			

			for (int i = 0; i < s4.length(); i++) {
				char c = s4.charAt(i);
				rev = c + rev;
			}
			System.out.print(rev + " ");
			rev="";
			
		}

	}
}

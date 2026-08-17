package com.stringexception;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String s = sc.nextLine();
		System.out.println(s);

		String s1 = "";
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			s1 = c + s1;
		}
		System.out.println("Reverse the string:"+s1);
		if(s.equalsIgnoreCase(s1)) {
			System.out.println("given string is a palindrome");
		}
		else {
			System.out.println("given string is not a palindrome");
		}

	}

}

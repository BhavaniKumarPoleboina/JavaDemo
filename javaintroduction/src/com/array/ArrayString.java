package com.array;

public class ArrayString {

	public static void main(String[] args) {
		String[] s = { "bhavani", "kumar", "Poleboina" };
		String a = "";
		for (int i = 0; i < s.length; i++) {
			a += s[i];
		}
		System.out.println(a);
		for (int i = 0; i < s.length; i++) {
			System.out.print(s[i] + " ");

		}
		
		System.out.println("\nReverse String:");
		for (int i = s.length-1; i >= 0; i--) {
			System.out.print(s[i] + " ");

		}
		
	}
	

}

package com.array;

public class EvenPositonsInArray {

	public static void main(String[] args) {
		char[] s = { 'a', 'b', 's', 'c', 'd' };

		System.out.println("Even Positions and data in Array:");
		for (int i = 0; i < s.length; i = i + 2) {
			System.out.println(i + "=" + s[i]);
		}
		System.out.println("Odd Positions and data in Array:");
		for (int i = 0; i < s.length; i++) {
			if (i % 2 != 0)
				System.out.println(i + "=" + s[i]);
		}

	}

}

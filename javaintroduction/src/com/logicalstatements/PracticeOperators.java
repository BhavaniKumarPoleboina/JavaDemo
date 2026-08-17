package com.logicalstatements;

public class PracticeOperators {

	public static void main(String[] args) {
		int a = 1, c = 2;
		int n = ++a + c + c++;
		System.out.println(n); // 2 2 3
	}
}
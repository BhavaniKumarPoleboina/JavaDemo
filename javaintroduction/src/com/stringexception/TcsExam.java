package com.stringexception;

public class TcsExam {

	public static void main(String[] args) {
		String s = "xyz8q1";
		char c;
		int sum1 = 0;
		for (int i = 0; i < s.length(); i++) {
			c = s.charAt(i);
			if (Character.isDigit(c)) {
				int a = Character.getNumericValue(c);
				sum1 += a;
			}

		}
		System.out.println(sum1);

	}

}

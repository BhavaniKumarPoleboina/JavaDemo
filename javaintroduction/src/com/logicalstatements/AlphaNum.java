package com.logicalstatements;

public class AlphaNum {

	public static void main(String[] args) {

		String s = "a9b7c5";

		for (int i = 1; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (Character.isDigit(ch)) {
				String s1 = "" + ch;
				int n = Integer.parseInt(s1);
				for (int j = 1; j <= n; j++) {
					System.out.print(s.charAt(i - 1));

				}
			}

		}

	}

}

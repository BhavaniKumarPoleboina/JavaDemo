package com.stringexception;

public class CharacterMethods {

	public static void main(String[] args) {

		Character c = new Character('A');
		int a = c.charValue();
		System.out.println(a);
		char s = 's';
		System.out.println("This is letter or digit:" + Character.isLetterOrDigit(s));

		// isLetter():return true if the character is letter otherwise it return false
		if (Character.isLetter(s)) {
			System.out.println("This is letter");
			// isDigit():return true if the character is digit otherwise it return false.
		} else if (Character.isDigit(s)) {
			System.out.println("This is digit");
		} else {
			System.out.println("not letter");
		}

		// isLowerCase():return true if character in lowercase otherwise it returns
		// false.
		boolean m1 = Character.isLowerCase(s);
		System.out.println(m1);
		// isUpperCase():return true if character is uppercase.
		boolean m2 = Character.isUpperCase(s);
		System.out.println(m2);
		System.out.println(Character.isAlphabetic(50));
		String m12 = "bhavani";
		System.out.println(m12.toLowerCase());
		System.out.println(Character.toLowerCase(s));
		char c1 = m12.charAt(0);

		// isTitleCase():return true if the starting character is capital letter.
		// toTitleCase():return newString to if starting letter is lower case then
		// convert the starting letter into a upper case.
		System.out.println(Character.toTitleCase(c1) + m12.substring(1).toLowerCase());
		char m123 = '2';
		// Character.getNumericValue(): convert a character representing a digit or a
		// numeric character into its corresponding integer value.
		System.out.println(Character.getNumericValue(m123) % 2 == 0);

		String s1 = "bhavani kumar";

		StringBuffer sb = new StringBuffer("BhavanikumarPoleboina");
		System.out.println(sb.length());
		sb.ensureCapacity(20);
		System.out.println(sb.capacity());

		sb = sb.append("nara");
		System.out.println(sb);
		sb.delete(1, 9);
		System.out.println(sb);
		sb.deleteCharAt(8);
		System.out.println(sb);
		sb.insert(1, "bhava");
		System.out.println(sb);
		sb.replace(1, 3, "Bhavani Kumar");
		System.out.println(sb);
		System.out.println(sb.substring(2));
		System.out.println(sb.substring(1, 10));
	
		

	}

}

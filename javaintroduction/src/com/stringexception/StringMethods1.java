package com.stringexception;

public class StringMethods1 {

	public static void main(String[] args) {

		String s = "vcube";
		String s1 = "Vcube";

// equals():Compares this string to the specified object
		System.out.println(s.compareTo(s1));

// contains(char c):return true if passed contain the string otherwise it return false. 
// or Returns true if and only if this string contains the specified
// sequence of char values.
		System.out.println(s.contains("mnaa"));

// compareTo():compare each characters in both string if two string are equal
// return 0 otherwise return difference between the mismatch characters.
		System.out.println(s.compareTo(s1));
		System.out.println(s.compareToIgnoreCase(s1));

		if (s.equalsIgnoreCase(s1)) {
			System.out.println("Both are same");
		} else {
			System.out.println("Both are not same");
		}

		char c2;
		for (int i = 0; i < s.length(); i++) {

// charAt(): Return char value at specific index.
			c2 = s.charAt(i);

// codePointAt():Return char uni-code at specific index.
			System.out.println(s.codePointAt(i));
		}

		String str = "Bhavani kumar";
		String str1 = "Kumar";
		String str2 = str.concat(str1);
// concat():to add one string with another String.
		System.out.println("concat:" + str2);

// endsWith(string s):Tests if this string ends with the specified suffix it
// returns true otherwise it returns false.
		System.out.println(str2.endsWith("nn"));

// indexOf(String c):returns the index of first occurrence of specified character.
		System.out.println(str.indexOf("a"));

// indexOf(String c,start Index):Returns the index within this string of the
//  first occurrence of the specified substring, starting at the specified index.
		System.out.println(str.indexOf('a', 3));

		String s5 = "";

// isEmpty():return true if string length is 0.
		boolean s6 = s5.isEmpty();
		System.out.println(s6);

// join(delimiter(symbol or space),character or string):join() method
// concatenates the given elements with the delimiter and returns the
// concatenated string.if element is null then null is added.

		String s4 = String.join("-", "Poleboina", "Bhavani", "Kumar");
		System.out.println("Join Methods:" + s4);

		String s10 = String.join("-->", str.split(" "));
		System.out.println(s10);

// lastIndexOf():return the last occurrence index value of passed specified
// character or string.
		System.out.println(str.lastIndexOf("kumar"));

// lastIndexOf(char ch, int fromIndex):It returns the index of the last
// occurrence of the specified character, searching backward starting at the specified index.

		System.out.println(str.lastIndexOf("a", 5));
//replace(old,new):Returns String resulting from replacing the all old
//character with new characters.
		String s11 = str.replace('a', 'm');

		System.out.println(s11);

		String s12 = "greeksforgreeks";
		System.out.println(s12.replace("greeks", "B"));

		String s13 = "Bhavani Kumar Poleboina";
		System.out.println(s13.replace(" ", "-->"));

		String s14 = "My name is Khan. My name is Bob. My name is Sonoo.";
		System.out.println(s14.replace("is", "-->"));
		System.out.println(s14.replaceAll("is", "are"));

// replaceAll(regexp,string):Replaces each substring of this string that matches the given regular expression with the given replacement.
		System.out.println(s14.replaceAll("\\s", "-->"));

// replaceFirst(old,new): return new string that replace the first characters of
// string with new string
		System.out.println(s14.replaceFirst("a", "s"));

// split(regexp):The split() method splits a string into an array of substrings
// using a regular expression as the separator.
		String[] arr = s14.split(" ");
		for (String arr1 : arr) {
			System.out.print(arr1 + " ");
		}
		System.out.println();
		String s15 = "BHAVANI KUMAR POLEBOINA";

//toLowerCase():convert the upper case into lower case.
		System.out.println(s15.toLowerCase());
		String s1s = s15.toLowerCase();

//toUpperCase():convert the lower case into upper case.
		System.out.println(s1s.toUpperCase());

//trim(): to remove the white spaces starting and ending of the string.
		String s17 = "    Bhavani Kumar Poleboina       ";
		String s16 = s17.trim();
		System.out.println(s16);

		StringMethods1 sm = new StringMethods1();
		System.out.println(String.valueOf(sm));
		System.out.println(String.valueOf("Nama"));

//substring(start,end):returns a substring from the string.
		System.out.println(s16.substring(1, 10));

		String a = "Bhavani";
		// toString():
		System.out.println(a.toString());

		// subSequence(start,end):return substring from string.
		System.out.println(a.subSequence(1, 4));

		// intern():string object state move from heap area to string constant pool.
		// toCharArray():Converts this string to a new character array.
		char[] m = a.toCharArray();
		for (char m1 : m) {
			System.out.print(m1 + " ");
		}

		// String.valueOf():it convert any primitive data type into string.
	}

}

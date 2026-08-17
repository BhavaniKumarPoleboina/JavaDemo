package com.logicalstatements;

public class OperatorsOfRelations {

	public static void main(String[] args) {

		// Bitwise AND:both must be true then give the true;
		System.out.println(true & true); // true
		System.out.println(true & false);// false
		System.out.println(false & true);// false
		System.out.println(false & false);// false

		System.out.println("Bitwise OR:");
		// Bitwise OR:Anyone is true then give the true
		System.out.println(true | true);// true
		System.out.println(false | false);
		System.out.println(false | true);// true
		System.out.println(true | false);// true

		System.out.println("Bitwise XOR:");
		// Bitwise XOR: if both are same then give the false
		System.out.println(true ^ true);
		System.out.println(true ^ false);
		System.out.println(false ^ true);
		System.out.println(false ^ false);

		int a = 10;
		int b = 12;
		int c = a << b;
		int d = a >> b;
		System.out.println(c);
		System.out.println(d);
	}

}

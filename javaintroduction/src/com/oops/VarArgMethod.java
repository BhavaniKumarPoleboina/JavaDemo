package com.oops;

public class VarArgMethod {

	public static void main(String[] args) {
		VarArgMethod v = new VarArgMethod();
		v.addition("", 10);
		v.addition("", 20, 100);
		v.addition("", 40, 50, 600);
		v.addition("", 12, 33, 444, 555, 555);

	}
    //The variable argument type int of the method addition must be the last parameter
	void addition(String m, int... a) {
		int n = 0;
		for (int a1 : a) {
			n += a1;
		}
		System.out.println("sum:" + n);
	}

//	void addition(int a, int b) {
//		System.out.println("Two arguement methods");
//		int c = a + b;
//		System.out.println(c);
//	}
//
//	void addition(int a, int b, int c) {
//		System.out.println("three parameter method");
//		int d = a + b + c;
//		System.out.println(d);
//	}

}

package com.javafunda;

import java.util.Scanner;

public class MethodWithArg {

	static Scanner s2 = new Scanner(System.in);

	public static void main(String[] args) {
		
		MethodWithArg m1 = new MethodWithArg();
		int a = m1.addition(20,50);
		int b = m1.subtraction(200, 500);
		int c = m1.multiply(3, 4, 5, 6);
		float d = m1.divison2(3, 4);
		String s1=m1.getAddress("AP", "Giddalur");
		String s = m1.name("Bhavani");
		int e=m1.age(20);
		System.out.println("Addition:" + a);
		System.out.println("Subtraction:" + b);
		System.out.println("Multiply:" + c);
		System.out.println("name:" + s);
		System.out.println("division:" + d);
		System.out.println("Address:"+s1);
		System.out.println("Age:"+e);

	}

	int addition(int a, int b) {
		int c = a + b;
		return c;

	}

	int subtraction(int a, int b) {
		int d = b - a;
		return d;
	}

	int multiply(int a, int b, int c, int d) {
		int e = a * b * c * d;
		return e;
	}

	float divison2(int a, int c) {
		float c1 = a + c;
		return c1;
	}

	String name(String n) {
		return n;
	}
	String getAddress(String state,String city) {
		return state+"," +city;
	
	}
	int age(int a) {
		return a;
	}
}

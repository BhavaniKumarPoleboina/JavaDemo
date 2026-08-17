package com.javafunda;

import java.util.Scanner;

public class TypeOfMethods1 {
	
    Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	int b=s.nextInt();

	public static void main(String[] args) {

		TypeOfMethods1 t1 = new TypeOfMethods1();
		t1.addition();
		t1.multiply();
		t1.division();
		t1.module();

	}

	void addition() {
		System.out.println("Addition");
		//int a = 1000;
		//int b = 1050;
		int c = a + b;
		System.out.println("Addition of two values:" + c);
		subtraction();
	}

	void subtraction() {
		System.out.println("Subtraction");
		//int a1 = 1000;
		//int b1 = 1050;
		int c1 = a - b;

		System.out.println("subtraction of the two values:" + c1);

	}

	void multiply() {
		System.out.println("Multiplication");
		//int a2 = 100;
		//int b2 = 5;
		int c2 = a * b;
		System.out.println("Multiplication of the two values:" + c2);
	}

	void division() {
		System.out.println("Division");
		//float a3 = 1000;
		//float b3 = 103;
		float c3 = a / b;
		System.out.println("Dvision of the two values:" + c3);

	}

	void module() {
		System.out.println("Modules");
		//int a = 1000;
		//int b = 108;
		int c = a % b;
		System.out.println("module of the two number:" + c);
	}
}

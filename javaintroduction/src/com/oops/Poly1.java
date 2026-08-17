package com.oops;

import java.io.IOException;

public class Poly1 {

	public static void main(String[] args) {
		Poly1 p = new Poly1();
		System.out.println(p.method10(10.0));
		System.out.println(p.method10(10,10));

	}
	double method10(double q) {
		System.out.println("this is a method10");
		return q;
	}
	int method10(int a,int b) {
		System.out.println("This is a method10 using int");
		return a+b;
	}

	void method1(int a) {
		System.out.println(a);
	}

	int method2(int a) {
		return a;
	}

	Integer method3(int a) {
		return a;
	}

	protected double method4(int b) {
		return b;
	}
	
	private int method6(int m){
		return m;
	}
	
	final void method7() {
    	System.out.println("Final method in super class");
    }
	
	
}

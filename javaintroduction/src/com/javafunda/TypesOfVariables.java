package com.javafunda;

public class TypesOfVariables {

	// Instance variable
	int a = 10;
	String s = "Bhavani";

	// static variable
	static int a1 = 20;
	static String s1 = "Poleboina";
    //instance method
	void method1() {
		System.out.println("instance method started");
		System.out.println(a);
		System.out.println(s);
		System.out.println("Instance method ended");

	}
	//static method
    static void method2() {
    	System.out.println("Static method started");
    	System.out.println(a1);
    	System.out.println(s1);
    	System.out.println("Static method ended");
    }
	public static void main(String[] args) {
		//This are local variable or temporary variables
		int a=100;
		String s="Hyderabad";
		TypesOfVariables t=new TypesOfVariables();
		t.method1();
		TypesOfVariables.method2();
		//accesing the local variable within the method,you cannot access the outside of the methods
		System.out.println(a);
		System.out.println(s);
	}

}

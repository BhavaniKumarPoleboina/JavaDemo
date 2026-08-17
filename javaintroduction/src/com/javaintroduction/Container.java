package com.javaintroduction;

public class Container {
	
	
	//static variable
	static Container c1=new Container();
	static int a=100;
	static String c="VCUBE";
	
	
	//instance variable
	int d=500;
	String i="Poleboina";
	
	//static block:static block execute after the static variable executed and first the static variable load into memory 
	//and then static block is load into memory.
	static{
	
		System.out.println(c);
		System.out.println("Static block1");	
		
	}
	
	
	//instance blocks
	{
		System.out.println("hello Instance Block!!");
		System.out.println(d);
	}
	
    
    //main method
	public static void main(String[] args) {
		System.out.println("Hello main method !!");
		System.out.println(a);
		System.out.println(c);
		Container c1=new Container();
		System.out.println(c1.d);
		method1();
		

	}
	
	//static methods
	static void method1() {
		System.out.println(c1.i);
		System.out.println("Static method1!!!");
	}
	
	//instance block
	{
		System.out.println(a);
		System.out.println("Instance block 1");
	}

}

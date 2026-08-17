package com.javafunda;

public class TestConstructor {
	int a,b;
	static int s3=10000;
	public TestConstructor() {
	  System.out.println("No arg constructor");
	}
	TestConstructor(int i,int c) {
		a=i;
		b=c;
		
	}
	//static void main() 
		//System.out.println("main method");
	

	public static void main(String[] args) {
		TestConstructor t=new TestConstructor();
		TestConstructor t1=new TestConstructor(1,2);
		System.out.println(t1.a);
		System.out.println(t1.b);
		//main();
		System.out.println(TestConstructor.s3);
	
	}
	static {
		System.out.println("hello static blocks");
	}
	{
		System.out.println("Hello instance block");
	}
	

}

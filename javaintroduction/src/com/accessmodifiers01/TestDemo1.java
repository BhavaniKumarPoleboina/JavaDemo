package com.accessmodifiers01;

// we cannot use the private keyword to the class.
//we can use the public keyword to the class.
public class TestDemo1 {
	
	//we can use the private keyword to the instance variables
	private int a1=10;
	private String a="Bhavani";
	
	
	
	//we can the private key word to the static variable
	private static int s=65;
	private static String s1="Vcube";
	
	//we can use default to all variable
	int b=90;
	String b1="Default variable";
	
	//protected is used to the variable
	protected int m=89;
	protected String m1="Protected";
	
	protected static int m2=78;
	protected static String m3="Java virtual machine";
	
	
	//public keyword is used for the variable
	public int p=100;
	public String p1="Public variables";
	
	
	
	//we can use the private keyword to the static method
	private static void method2() {
		System.out.println("static method");
	}
	
	//default method2
	void method3(){
		System.out.println("Default Method!!!");
		
	}
	
	
	static void method4(){
		System.out.println("Default method2!!!");
	}
	
	//protected used to methods
	protected void method6() {
		System.out.println("Protected method1!!!");
	}
	
	
	//we can use the public keyword to the methods
	public void method5(){
		System.out.println("Public method");
	}
	
	//We can use private keyword to the constructor but when the this class object create within class, 
	// if they create the object in another class they show error in the within class
//	private TestDemo1() {
//		System.out.println("Constructor1!!");
//	}
	
	//we cannot use the private keyword,public,protected to the blocks
	//scope of the <default> is same of the scope of the 
	{
	    System.out.println("hello This is instance variable");
	}
	
	static{
		System.out.println("Static Block");
	}
	
	//if you are not provide any access modifiers to constructors ,it have a default keyword.
	//Public keyword is used for the constuctor it can access the this constructors within the package and outside of the package
	public TestDemo1(){
		System.out.println("Default Constructors");
	}
    
	public static void main(String[] args) {
	
		TestDemo1 t1=new TestDemo1();
		System.out.println(t1.a1);
		System.out.println(t1.a);
		
		t1.method1();
		method2();
		t1.method3();
		method4();
		t1.method5();
		
		
		
		
	}
	//we can use the private keyword to the instance method
		private void method1() {
			System.out.println("Hello Instance method");
			
		}
		
		private class Test1 {
			 void run() {
				System.out.println("Hello Inner class");
			}
			public static void main(String[] args) 
			{
				TestDemo1 t3=new TestDemo1();
				Test1 t2=t3.new Test1();
				System.out.println("Hello");
				t2.run();
				
				
				
			}
	    }

}

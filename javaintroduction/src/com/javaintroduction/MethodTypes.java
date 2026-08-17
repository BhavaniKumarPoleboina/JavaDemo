package com.javaintroduction;

public class MethodTypes {

	public static void main(String[] args) {
		int x=100;
		System.out.println(x);
		System.out.println("Hello main method");
		MethodTypes t=new MethodTypes();
		t.hello();
		welcome();
	}
	static void welcome() {
		System.out.println("Hello this is static method");
	}
   void hello() {  
    	System.out.println("Hello Vcube");
    	addition(3,5);
   }
    {
    	System.out.println("hello this instance block");
    }
    static {
    	System.out.println("Hello static block");
    	
    }
    void addition(int a,int b) {
    	int c=a+b;
    	System.out.println("Total:"+c);
    }
}

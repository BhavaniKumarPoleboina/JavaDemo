package com.javaintroduction;

public class Example {
	
	//static methods
	 //Example e1=new Example();
	 static void method1() {
	      System.out.println("Hello method1");
	      method2();
			
	}
	 static void method2() {
	      System.out.println("hello method2");
	      method3();
			
	}
	 static void method3() {
	      System.out.println("hello method3");
	      method4();
			
	}
	 static void method4() {
	      System.out.println("hello method4");
	      method5();
			
	}
	 
	 static void method5() {
	      System.out.println("hello method5");
	}
	 
	
	public static void main(String[] args) {
		System.out.println("Main method!!!");
		method1();
		Example e1=new Example();
		e1.instance1();
		

	}
//instance methods	
	 void instance1() {
		 System.out.println("Hello Instance1");
		 instance2();
	 }
     void instance2() {
    	 System.out.println("hello instance2");
    	 
    	 instance3();
     }
     void instance3() {
    	 System.out.println("hello instance3");
    	 
    	 instance4();
     }
     void instance4() {
    	 System.out.println("hello instance4");
    	 
    	 instance5();
     }
     void instance5() {
    	 System.out.println("hello instance5");
    	 
     }

}

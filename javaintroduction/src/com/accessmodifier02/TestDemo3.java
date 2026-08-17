package com.accessmodifier02;
import com.accessmodifiers01.TestDemo1;

public class TestDemo3 extends TestDemo1{

	public static void main(String[] args) {
		TestDemo1 t3=new TestDemo1();
		t3.method5();
		System.out.println(t3.p);
		System.out.println(t3.p1);
		
		
		//Accessing the protected data members in outside of the package but u can access datamembers with subclass references. 
		//u cannot access the reference of the superclass.
		
	
		TestDemo3 t4=new TestDemo3();
		System.out.println("Accessing the protected Data");
		t4.method6();
		System.out.println(t4.m);
		System.out.println(t4.m1);
		

	}

}

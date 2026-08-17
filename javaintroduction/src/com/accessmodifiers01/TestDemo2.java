package com.accessmodifiers01;

public class TestDemo2 {

	public static void main(String[] args) {
		TestDemo1 t2=new TestDemo1();
		
		System.out.println("Access the Default Varibles and methods in another class of within the package");
		t2.method3();
		System.out.println(t2.b);
		System.out.println(t2.b1);
		
		//accessing the public variable and methods in another class
		t2.method5();
		System.out.println(t2.p);
		System.out.println(t2.p1);
		System.out.println(t2.m);
		System.out.println(t2.m1);
		System.out.println(TestDemo1.m2);
		System.out.println(TestDemo1.m3);
		
		t2.method6();
		
	}

}

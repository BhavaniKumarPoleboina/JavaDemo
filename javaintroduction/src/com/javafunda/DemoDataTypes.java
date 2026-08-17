package com.javafunda;

public class DemoDataTypes {
	
	//primitive datatypes for instance variable
	byte b;
	short s;
	int i;
	long l;
	
	float f;
	double d;
	
	char c;
	boolean b1;
	
	
	static byte b2;
	static short s1;
	static int i1;
	static long l1;
	
	static float f1;
	static double d1;
	
	static char c1;
	static boolean b3;
	{
		System.out.println("Instance block Datatype");
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		
		System.out.println(f);
		System.out.println(d);
		
		System.out.println(c);
		System.out.println(b1);
		
		
	}
	
	static {
		System.out.println("Static Block Variable Declaration:");
		System.out.println(b2);
		System.out.println(s1);
		System.out.println(i1);
		System.out.println(l1);
		
		System.out.println(f1);
		System.out.println(d1);
		System.out.println(c1);
		System.out.println(b3);
	}
	
	

	public static void main(String[] args) {
		
		DemoDataTypes d1=new DemoDataTypes();
		System.out.println("Instance block variables:");
		System.out.println(d1.b);
		System.out.println(d1.s);
		System.out.println(d1.i);
		System.out.println(d1.l);
		
		System.out.println(d1.f);
		System.out.println(d1.d);
		
		System.out.println(d1.c);
		System.out.println(d1.b1);
		System.out.println();
		System.out.println();
		System.out.println("Static datatype declaration:");
		System.out.println(DemoDataTypes.b2);
		System.out.println(s1);
		System.out.println(i1);
		System.out.println(l1);
		
		System.out.println(f1);
		System.out.println(d1);
		System.out.println(c1 + "\n" + b3);
		method1();
		d1.method2();

	}
	static void method1() {
		System.out.println("Static datatype declaration1:");
		System.out.println(b2);
		System.out.println(s1);
		System.out.println(i1);
		System.out.println(l1);
		
		System.out.println(f1);
		System.out.println(d1);
		System.out.println(c1 + "\n" + b3);
		
		
		
	}
	void method2() {
		System.out.println("Instance variables in instance methods:");
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		
		System.out.println(f);
		System.out.println(d);
		
		System.out.println(c);
		System.out.println(b1);
	}

}

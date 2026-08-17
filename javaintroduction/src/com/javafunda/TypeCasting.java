package com.javafunda;

public class TypeCasting {
	
	
	//type casting means that convert the one datatype into another datatype.
	//syntax: <data type> variablename = (<datatype>) value
	byte b = (byte) 129; //byte value can u store from -127 to 128. it has 1 byte memory allocation (1 byte=8 bits)
	short s =(short)520000; // short value can store from the -32768 to 32767 it has a 2byte memory allocation (2byte=16 bits)
	int i=2147483647; //integer value can store from -2147483648 to 2147483647 it has 4byte memory allocation(4bytes=32 bits)
	long l=96664875574738888L;// long values can store from -9223372036854775808 to 9223372036854775807 it has 8byte memory allocation (8bytes=64)
	
	float f=3.12344336547F;
	double d=4855583.65333388282883;
	
	char c='b';
	char c1=85; 
	boolean b1;
	

	public static void main(String[] args) {
		TypeCasting t=new TypeCasting();
		
		System.out.println(t.b);
	    System.out.println(t.s);
	    System.out.println(t.i);
		System.out.println(t.l);
		System.out.println(t.f);
		System.out.println(t.d);
		System.out.println(t.c);
		System.out.println(t.c1);
		System.out.println(t.b1);
		

	}

}

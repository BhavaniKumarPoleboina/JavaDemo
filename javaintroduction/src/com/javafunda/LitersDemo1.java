package com.javafunda;

//integral literals

public class LitersDemo1 {

	public static void main(String[] args) {
		// Decimal Literals (base 10 : 0 to 9)
		int a = 123;
		int a1 = 1230;
		// Octal Literals (base 8 : 0 to 7)
		// Any number starts with 0 that is Octal we can say and need to calculate base8
        //int a4 = 0678;//
		// The literal 0678 of type int is out of range, because octal can store up to 7 only.

		int a2 = 01453;
		System.out.println(a);
		System.out.println(a1);
		System.out.println(a2);
		// Hexa Decimal Literals (Base 16 : 0 to 9 and a-f or A-F)
		// a=10, b=11,c=12,d=13,e=14,f=15

		int a3=0x234;
		int a4=0x343;
		int a5=0xbeee;
		System.out.println(a3);
		System.out.println(a4);
		System.out.println(a5);
		
		float f1=123;
		float f2=0123;
		float f3=123.1F;
		float f4=0123.0F;
		float f5=01233;
		float f6=0X345F;
		float f7=0453f;
		//Invalid hex literal number because of the hexdecimal dont accept the floating values.
		//float f8=0X528.9F;
		System.out.println(f1);//123.0
		System.out.println(f2);//83.0
		System.out.println(f3);//123.1
		System.out.println(f4);//123.0
		System.out.println(f5);//667.0
		System.out.println(f6);//13407.0
		System.out.println(f7);//453.0
		//string literals
		String s1="hello";
		String s2=new String("");
		String s3=null;
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		
		//char literals can also stores a unique values and ASCII values
		char c1='d';
		char c2='s';
		char c3=109;
		int c4=c2;
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		 
		char c5='\u1059';
		char c6='\u5091';
		System.out.println(c5);
		System.out.println(c6);
		
		//boolean values
		boolean bi1=true;
		boolean bi2=false;
		System.out.println(bi1);
		System.out.println(bi2);
		
		
		
		
		
		
		
		
	
	
	}

}

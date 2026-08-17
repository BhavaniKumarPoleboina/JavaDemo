package com.javafunda;

public class Arrays1 {

	public static void main(String[] args) {
		char[] c= new char[5];
		System.out.println(c[3]);
		c[3]='k';
		System.out.println(c[3]);
		System.out.println(c.length);

		
		String str="Java";
		String str1="Java";
		String str2=new String("Java");
		String str3=new String("Java");
		System.out.println(str==str1 && str1!=str2 );
		System.out.println(str2==str3);
		
	}

}

package com.stringexception;

public class StringExcep2 {

	public static void main(String[] args) {
		String s=new String("Bhavani");
		String s1=new String("Bhavani");
		System.out.println(s + " = " + s1);
		String s2=new String(s1);
		System.out.println(s2);
		String s3="Vcube";
		String s4="Vcube";
		System.out.println(s3 + " " + s4);
	     s3=s3.concat(s4);
		System.out.println(s3);
		

	}

}

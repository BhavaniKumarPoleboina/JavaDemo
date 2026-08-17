package com.javafunda;

import java.util.Scanner;


public class TypeOfMethod2 {
	
	Scanner s1=new Scanner(System.in);

	public static void main(String[] args) {
		TypeOfMethod2 t2=new TypeOfMethod2();
		String name1=t2.name();
		int age1=t2.age();
		String email1=t2.mail();
		String email2=t2.gender();
		long phone=t2.phoneNo();
		String add=t2.address();
		System.out.println("***Profile Details***");
		System.out.println("Name:"+name1);
		System.out.println("Age:"+age1);
		System.out.println("EmailId:"+email1);
		System.out.println("Gender:"+email2);
		System.out.println("Phone No:"+phone);
		System.out.println("Address:"+add);
		
		

	}
	
	String name() {
		System.out.println("Enter your Name:");
		String s=s1.nextLine();
		return s;
	}
	public int age() {
		System.out.println("Enter Your Age:");
		int s2=s1.nextInt();
		s1.nextLine();
		return s2;
	}
	
	
	String mail() {
		System.out.println("Enter Your EmailNo:");
		String a=s1.nextLine();
		return a;
	
	}
	String gender() {
		System.out.println("enter your Gender:");
		  String b=s1.nextLine();
		  return b;
		
	}
	long phoneNo() {
		System.out.println("enter your PhoneNo:");
		  long b1=s1.nextLong();
		  return b1;
		
	}
	String address() {
		System.out.println("enter your Address:");
		  String b2=s1.next();
		  return b2;
		
	}
}

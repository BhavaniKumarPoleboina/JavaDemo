package com.javafunda;

import java.util.Scanner;

public class ScannerExample {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number:");
		int a = sc.nextInt();
		System.out.print("enter second Number:");
		int b = sc.nextInt();
		ScannerExample s1=new ScannerExample();
		s1.addition(a,b);
		s1.sub(a,b);
		s1.multiply(a, b);
		s1.division(a,b);
	}
	 void addition(int a,int b) {
		int c = a+b;
		System.out.println("sum:"+c);
	}
	 void sub(int a,int b) {
		 int d=a-b;
		 System.out.println("Difference:"+d);
		 
	 }
	 void multiply(int a,int b) {
		 int m=a*b;
		 System.out.println("multiply:"+m);
	 }
     void division(int a,int b)
     {
    	double d=a/b;
    	System.out.println("Division:"+d);
     }
}

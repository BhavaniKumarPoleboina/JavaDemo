package com.javafunda;

import java.util.Scanner;

public class Scanner2 {
	//whenever uses the next()method after  nextInt() method then no need to declare the nextLine in the 
	//where you are used a next() method because of that next method do not skip the line.
	//when you uses the nextLine() method after the nextInt()method then You must declare the nexline() in where you use the nextInt()
   //because of where uses the different datatypes compiler skip line in console and you do not that line,u must declare that method()
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name:");
		String s1=sc.nextLine();
		System.out.println("Enter your Gender:");
		char c=sc.next().charAt(0);
		
		Scanner2 s=new Scanner2();
		s.details(s1,c);

	}
	
	void details(String s,char c) {
		System.out.println("Name:"+s);
		System.out.println("gender:"+c);
	}

}

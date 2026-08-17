package com.javafunda;

import java.util.Scanner;

public class Boolaen1 {

	public static void main(String[] args) {
		
		System.out.println("Welcome to Vcube");
		boolean b=welcome();
		
		if (b==true){
			hello();
		}
		else {
			System.out.println("you dont have age to learn the driving");
		}

	}
	static void hello() {
		System.out.println("hello to vcube");
		
	}
	static boolean welcome() {
		boolean status=false;
		System.out.println("Hello");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if (age>18) {
			status=true;
			
		}
		return status;
		
	}

}

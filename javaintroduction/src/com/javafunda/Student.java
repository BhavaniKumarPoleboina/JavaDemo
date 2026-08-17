package com.javafunda;

import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
		Student s=new Student();
		s.displayStudentInfo();

	}
	void displayStudentInfo() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Roll Number:");
		int i=sc.nextInt();
		System.out.println("Enter a Name:");
		String s=sc.next();
		sc.nextLine();
		System.out.println("Enter a Grade:");
		char c=sc.next().charAt(0);
		System.out.println("Enter a Gender:");
		char c1=sc.next().charAt(0);
		
	   System.out.println("***Student Details***");
	   System.out.println("Rollno:"+i);
	   System.out.println("Name:"+s);
	   System.out.println("Grade:"+c);
	   System.out.println("Gender:"+c1);
		
		
	}

}


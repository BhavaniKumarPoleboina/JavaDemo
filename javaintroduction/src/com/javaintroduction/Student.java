package com.javaintroduction;

public class Student {

	// instance variable
	int rollNo;
	String studentName;

	// static variable
	static int collegeId;
	static String collegeName;

	public static void main(String[] args) {
		System.out.println("Hello !!!");
		collegeId=522102;
		collegeName="Bapatla Engineering College";
        
		
		System.out.println("College Id:" + collegeId);
		System.out.println("College Name:" + collegeName);
		Student s1=new Student();
		
        
		s1.rollNo=489;
		s1.studentName="Bhavani Kumar";
		
		System.out.println("Roll No:" + s1.rollNo);
		System.out.println("Student Name:" +s1. studentName);
        
	}

}

package com.javafunda;

public class StudentCopy {
	String name;
	int rollNo;
	double marks;
	
	StudentCopy(String name,int rollNo,double marks){
		this.name=name;
		this.rollNo=rollNo;
		this.marks=marks;
	}
	StudentCopy(StudentCopy sc){
		this.name=sc.name;
		this.rollNo=sc.rollNo;
		this.marks=sc.marks;
		
	}
	void displayStudentDetails() {
		System.out.println(name);
		System.out.println(rollNo);
		System.out.println(marks);
		
	}


	public static void main(String[] args) {
		
		StudentCopy sc=new StudentCopy("bhavani",489,567.90);
		
		
		System.out.println("***copy constructor***");
		StudentCopy sc1=new StudentCopy(sc);
		System.out.println("name:"+sc1.name);
		System.out.println("RollNo:"+sc1.rollNo);
		System.out.println("Marks:"+sc1.marks);
		
		sc1.displayStudentDetails();
	}

}

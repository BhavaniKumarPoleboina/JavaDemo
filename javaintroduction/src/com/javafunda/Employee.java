package com.javafunda;

import java.util.Scanner;

public class Employee {
	int emp_id;
	String emp_name;
	double emp_sal;
	
	Employee(){
		System.out.println("no arg constructors");
		
	}
	
	Employee(int emp_id,String emp_name,double emp_sal){
		System.out.println("Parameterized constructor");
		
		this.emp_id=emp_id;
		this.emp_name=emp_name;
		this.emp_sal=emp_sal;
		
	}

	public static void main(String[] args) {
		Employee e1=new Employee();	
		e1.emp_id=9000;
		e1.emp_name="bhavani";
		e1.emp_sal=100000;
		System.out.println(e1.emp_id);
		System.out.println(e1.emp_name);
		System.out.println(e1.emp_sal);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a employee id:");
		int id1=sc.nextInt();
		System.out.println("Enter a employee name:");
		String name1=sc.next();
		System.out.println("Enter a employee Salary:");
		double sal1=sc.nextDouble();
		
		Employee e2=new Employee(id1,name1,sal1);
		
		
        e2.displayEmployeeInfo(id1,name1,sal1);
	}
	
	void displayEmployeeInfo(int id,String name,double sal) {
	     System.out.println("**Display the Employee Info**");
	     System.out.println("Employee ID:"+id);
	     System.out.println("Employee Name:"+name);
	     System.out.println("Employee Salary:"+sal);
	}

}

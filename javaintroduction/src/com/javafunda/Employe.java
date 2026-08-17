package com.javafunda;

public class Employe {
	int emp_id;
	String emp_name;
	
	{
		
	}

	// constructor with no-arguements
	Employe() {
		System.out.println("no-arg constructor");
	}

	Employe(int emp_id, String emp_name) {
		this.emp_id = emp_id;
		this.emp_name = emp_name;
		System.out.println("parameterized constructor");
		

	}

	public static void main(String[] args) {

		// creating a object by using default constructor
		// Employee()--->this is default constructor
		// if have a no constructor then compiler will provide default constructor.
		Employe t1 = new Employe();
		Employe t2 = new Employe(7, "msd");
		System.out.println(t2.emp_id);
		System.out.println(t2.emp_name);

	}

}

package com.accessmodifiers01;

public class Employee extends Person{

	public static void main(String[] args) {
		Person p2=new Person();
		p2.age1();
		p2.country1();
		p2.gender1();
		System.out.println(p2.age);
		System.out.println(p2.country);
		System.out.println(p2.gender);
		//private doesnot access private data outside of the class only access the public and <default>,protected data within package.
		
		Employee e1=new Employee();
		e1.age1();
		e1.country1();
		e1.gender1();
		System.out.println(e1.age);
		System.out.println(e1.country);
		System.out.println(e1.gender);
		
		
		
	}

}

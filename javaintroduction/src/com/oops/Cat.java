package com.oops;

public class Cat implements Animal{

	@Override
	public void sound() {
	   System.out.println("Meow Meow");
		
	}

	@Override
	public void walk() {
		System.out.println("Cat can walk and run");
		
	}

	@Override
	public void eat() {
		System.out.println("cat is eat rat");
		
	}

}

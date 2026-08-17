package com.oops;

public class TestDemo1 {
    
	//hiding the implementation in the cat class and show an functionalties what are written  in the animal class
	//this called a abstraction.
	public static void main(String[] args) {
		Animal c=new Cat();
		c.sound();
		c.eat();
		c.walk();
		
		
	}

}

package com.javafunda;

public class TestCMDDemo {
	static int a;
	public static void main(String[] args) {
		System.out.println("Hello Main Method!!");
		
		System.out.println(a);
		for(String name:args) {
			System.out.println(name);
		}

	}

}

package com.oops;

class Inher {
    int a=10;
	void method() {
		System.out.println("Method1");
	}
}

class Inheri extends Inher {
	void method1() {
		System.out.println("Method2");
		System.out.println(super.a);
	}

}

public class Inheritance1 {

	public static void main(String[] args) {
		Inheri i = new Inheri();
		i.method1();
		i.method();
		
		

	}

}

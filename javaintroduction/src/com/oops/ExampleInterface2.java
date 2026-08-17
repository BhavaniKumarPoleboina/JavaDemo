package com.oops;

public abstract class ExampleInterface2 implements ExampleInterface, ExampleInterface1 {

	@Override
	public void method1() {
		System.out.println("this is a method1");

	}

	@Override
	public void method2() {
		System.out.println("this is a method2");

	}

	@Override
	public void method3() {
		System.out.println("this is a method3");

	}

	public static void main(String[] args) {

//		ExampleInterface2 ei = new ExampleInterface2();
//		ei.method1();
//		ei.method2();
//		ei.method3();
//		ei.method4();
//		ei.method5();
//		ei.method6();
	}

	@Override
	public void method4() {
		System.out.println("this is a method4");

	}

	@Override
	public void method5() {
		System.out.println("this is a method5");

	}

	@Override
	public void method6() {
		System.out.println("this is method6");

	}

	abstract void method7();

}

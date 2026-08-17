package com.java8;
@FunctionalInterface
interface A{
	abstract void test();
}
class B{
	void name() {
		System.out.println("Optinal Class1");
	}
}
public class MethodRefernce {
	public static void main(String[] args) {
		B b=new B();
		A a=b::name;
		a.test();
	}
}

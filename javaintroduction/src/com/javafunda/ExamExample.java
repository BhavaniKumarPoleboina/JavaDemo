package com.javafunda;


class A{
	A(){
		System.out.println("Class A");
	}
	A(int a,int c){
		System.out.println(a + " " + c);
	}
}

class B extends A{
	B(){
		System.out.println("Class B");
	}
	B(int a,int c){
		System.out.println(a + " " + c);
	}
}

public class ExamExample {

	public static void main(String[] args) {
		B b1=new B();
		B b2=new B(6,7);
		

	}

}

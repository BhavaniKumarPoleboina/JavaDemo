package com.oops;


interface Myintern{
	
	
	void name();
	void age();
}
interface Myintern1{
	
	void add();
	
	void name1();
}

class My implements Myintern,Myintern1{

	@Override
	public void name() {
		System.out.println("name");
		
	}

	@Override
	public void age() {
		// TODO Auto-generated method stub
		System.out.println("age");
	}

	@Override
	public void add() {
		// TODO Auto-generated method stub
		System.out.println("add");
	}

	@Override
	public void name1() {
		// TODO Auto-generated method stub
		System.out.println("name1");
	}
	
}


public class Maaa{
	
	
	public static void main(String[] args) {
		
		
	}
	
}
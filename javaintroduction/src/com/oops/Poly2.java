package com.oops;

import java.io.IOException;

public class Poly2 extends Poly1{

	public static void main(String[] args) {
		Poly2 p=new Poly2();
		p.method1(22);
		int a=p.method2(90);
		System.out.println(a);
		System.out.println(p.method4(199));
		System.out.println(p.method6(190));
		p.method5();
		

	}
	void method1(int a) {
		System.out.println("ovveride method from parent class to child class:" +a);
	}
	
    int method2(int a) {
    	return a;
    }
    Double method3(Double a) {
    	return a;
    }
    
    public double method4(int b) {
    	return b;
    }
    
    
    int method6(int m)
    {
    	return m;
    }
    static int method5(){
    	System.out.println("Subclass override the static method");
    	return 0;
    }
   
}


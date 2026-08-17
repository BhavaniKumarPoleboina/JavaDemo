package com.javafunda;

public class Rectangle {

	double length;
	double width;

	Rectangle() {
		System.out.println("No arg constructors");

	}

	Rectangle(double length) {
		System.out.println("constructor with one arg to same values to diffrent variables");
		this.length = length;
		this.width = length;
	}

	Rectangle(double length, double width) {
		this.length = length;
		this.width = width;

	}

	public static void main(String[] args) {
		System.out.println("Hello Main Method");
		Rectangle r = new Rectangle();
		r.length = 9.0;
		r.width = 9.0;
		
		System.out.println("Length:" + r.length + "\n" + " Width:" + r.width);
		Rectangle r1 = new Rectangle(10.0);
		System.out.println("Length:" + r1.length);
		System.out.println("Breadth:" + r1.width);
		

		Rectangle r2 = new Rectangle(10, 8);

		System.out.println("constructor with two arguements has two doffrent values");
		System.out.println("length:" + r2.length);
		System.out.println("width:" + r2.width);
		

		double d = r1.calculateArea();
		System.out.println("Area of rectangle:" + d);
		double d1 = r.calculateArea();
		System.out.println("Area of rectangle:" + d1);
		double d2 = r2.calculateArea();
		System.out.println("Area of rectangle:" + d2);

	}

	double calculateArea() {
		return length * width;
	}

}

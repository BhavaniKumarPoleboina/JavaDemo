package com.javafunda;

import java.util.Scanner;

public class TemperatureConverter {

	public static void main(String[] args) {
		TemperatureConverter t = new TemperatureConverter();
		double d = t.celsiusToFahren();
		System.out.println("Fahrenheit:" + d + "°F");
		double f = t.fahrenheitToCelsius();
		System.out.println("Celsius:" + f + "°C");

	}

	double celsiusToFahren() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Celsius Temperature:");
		double c = s.nextDouble();
		double f = ((9.0 / 5.0) * c) + 32;
		return f;
	}

	double fahrenheitToCelsius() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Fahrenheit Temperature:");
		double d = s.nextDouble();
		double c = (d - 32) * (5.0 / 9.0);
		return c;
	}
}
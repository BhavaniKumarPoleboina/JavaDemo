package com.logicalstatements;

import java.util.Scanner;

public class TestDemo3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a First number:");
		int num1 = sc.nextInt();
		System.out.println("Enter a Second Number:");
		int num2 = sc.nextInt();

		System.out.println("Can you please a enter an opeter such +,-,*,/,%:");
		String sym = sc.next();
		int res;
		switch (sym) {
		case "+":
			res = num1 + num2;
			System.out.println("Adition of two variable:" + res);
			break;
		case "-":
			res = num1 - num2;
			System.out.println("Subtraction of two variable:" + res);
			break;
		case "*":
			res = num1 * num2;
			System.out.println("Multiplication of two variable:" + res);
			break;
		case "/":
			res = num1 / num2;

			System.out.println("Division of two variable:" + res);
			break;
		case "%":
			res = num1 % num2;
			System.out.println("Remainder of two variable:" + res);
			break;
		default:
			System.out.println("Invalid symbol !!");
		}

	}
}

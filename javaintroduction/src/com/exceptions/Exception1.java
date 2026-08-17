package com.exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number:");
		int a = sc.nextInt();
		System.out.println("Enter B Number:");
		int b = sc.nextInt();
		String an = null;
		int[] arr1 = new int[3];
		
		
		// NullpointerException:null dot(.) any operation is NPE.
		try {
			int c = sc.nextInt();
			arr1[0] = 10;
			arr1[1] = 100;
			arr1[2] = 19;
			arr1[3] = 1000;
			
			an.length();
			System.out.println(a / b);
			System.out.println("hello This try Block");
		} catch (ArrayIndexOutOfBoundsException es) {
			System.err.println("This occur when your giving element out of the size of array");
		}

		catch (NullPointerException np) {
			System.err.println("This null poitenr ");

		}

		// InputMismatchException:Is occurs when will give input as integer but by
		// mistake takes as string then this occurs.
		catch (InputMismatchException ie) {
			System.out.println("Input mismactch");
			System.out.println(ie.toString());
			System.out.println(ie.getMessage());

		}

		catch (ArithmeticException ar) {
			System.err.println("This is an Arthmatic Exception");
		}

		catch (Exception e) {
			System.err.println(e.getMessage());
		}
		System.out.println("main mehod end");
	}

}

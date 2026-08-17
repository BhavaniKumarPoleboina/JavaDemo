package com.exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception2 {

	public static void main(String[] args) {
		System.out.println("Methods starts!!");
		int[] arr=new int[3];
		String s="bhavanu 1111";
		String ss=null;
		Scanner sc=new Scanner(System.in);
		
		
		
		try {
//			arr[0]=10;
//			arr[1]=20;
//			arr[2]=30;
//			arr[3]=40;
//		   s.charAt(30);
//		   ss.length();	
		   int a=sc.nextInt();
		   //This exception is thrown when you attempt to access an array index that is out of bounds.
		}catch(ArrayIndexOutOfBoundsException e) {
			System.err.println("Array Index out of Bounds");
		}
		//If you will get value over length of the string then you its arises. 
		catch(StringIndexOutOfBoundsException e) {
			System.err.println("String Index out Bounds Exceptions");
		}
		//nullpointer:we will get whenever null dot(.) any operation.		
		catch(NullPointerException es) {
			System.err.println("This null pointer Exceptions");
		}
		
		//it will get the whenever will give input as another data type values then will you get the this exception.
		catch (InputMismatchException e) {
		    System.err.println("This msg is input mismatch");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("Finally executed");
		}
		System.out.println("Method ends!!");

	}

}

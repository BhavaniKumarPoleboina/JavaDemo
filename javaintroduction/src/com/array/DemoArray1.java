package com.array;

import java.util.Scanner;

public class DemoArray1 {

	public static void main(String[] args) {
		int arr[][] = new int[3][5];

		arr[0][0] = 56;
		// arr[0][1]=56;
		// arr[0][2]=56;
		// arr[0][3]=56;
		arr[0][4] = 56;
		arr[1][1] = 56;
		arr[2][2] = 56;
		arr[1][3] = 56;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(++arr[i][j] + " ");

			}
			System.out.println();
		}

//		String[] names = new String[10];
//		for (int i = 0; i < names.length; i++) {
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter " + i + " Name:");
//			names[i] = sc.next();
//		}

//		for (int i = 1; i < names.length; i++)
//			System.out.print("Names:" + names[i] + " ");
		
		
	  int a[]=new int[5];
	  for (int i =0;i<a.length;i++) {
		  Scanner s1=new Scanner(System.in);
		  System.out.println("Enter a number:");
		  a[i]=s1.nextInt();
	  }
	  for (int i=0;i<a.length;i++) {
		  if (a[i]%2==0) {
			  System.out.print("even" + " ");
		  }
		  else {
			  System.out.print("odd" + " ");
		  }
	  }

	}
	


}

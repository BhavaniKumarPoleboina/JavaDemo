package com.dsa;

import java.util.Scanner;

public class Insertbegin {

	public static void main(String[] args) {
	
		// insert the elements in the middle of an array
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an size of an array:");
		int n=sc.nextInt();
		int[] a=new int[n];
		System.out.println("Enter an value:");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println(" ");
		for(int j=0;j<n;j++) {
			System.out.print(a[j] + " ");
		}
		int[] b=new int[a.length+1];
		System.out.println("Enter an value to be added:");
		int ele=sc.nextInt();
		System.out.println("Enter an index where to be added:");
		int index=sc.nextInt();
		for(int i=0;i<b.length;i++) {
			if(i==index) {
				b[i]=ele;
			}
			else if(i < index) {
				b[i]=a[i];
			}
			else {
				b[i]=a[i-1];
			}
		}
		System.out.println("After Added the element into array:");
		for(int i=0;i<b.length;i++) {
			System.out.print(b[i] + " ");
		}
	}

}

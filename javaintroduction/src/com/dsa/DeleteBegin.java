package com.dsa;

import java.util.Scanner;

public class DeleteBegin {

	public static void main(String[] args) {
		
		// delete the element from the begining in array
		int[] a= {1,2,3,4,5};
		int size=a.length;
		
		if(size==0) {
			System.out.println("Array is Empty");
			return;
		}
		
		for(int i=1;i<size;i++) {
			a[i-1]=a[i];
		}
		size--;
		
		System.out.println("After deleting element from begining in Array:");
		for(int i=0;i<size;i++) {
			System.out.print(a[i] + " ");
		}
		
		
		int b[]=new int[size-1];
		for(int i=0;i<size-1;i++) {
			b[i]=a[i];
		}
		
		System.out.println("\n delete the last element");
		for(int ele=0;ele<b.length;ele++) {
			System.out.println(b[ele]);
		}
		
		
		// delete the element from the middle of the array
		
		int a1[]= {1,2,3,4,5,6};
		int b1[]=new int[a1.length-1];
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an index to remove the element From array:");
		int index=sc.nextInt();
		for(int i=0;i<index;i++) {
			b1[i]=a1[i];
		}
		for(int j=index;j<b1.length;j++) {
			b1[j]=a1[j+1];
		}
		
		for(int ele:b1) {
			System.out.println(ele);
		}
		
		

	}

	
}

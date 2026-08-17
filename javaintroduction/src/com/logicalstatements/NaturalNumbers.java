package com.logicalstatements;

import java.util.Scanner;

public class NaturalNumbers {

	
	NaturalNumbers(){
		System.out.println("Bhavani");
	}
	
	NaturalNumbers(int n){
		System.out.println(n);
	}

	

	
	public static void main(String[] args) {
		
		NaturalNumbers nn=new NaturalNumbers(15);
		System.out.println("Enter an upto natural number:");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int sum=0;
		for(int i=1;i<=a;i++) {
			sum+=i;
		}
		
		System.out.println(sum);
		
        System.out.println("Enter an number for multiplication:");
        int b=sc.nextInt();
        for(int i=1;i<=10;i++) {
        	System.out.println( b + "*" + i + "=" + b*i);
        }
        
        
        
        int n=1002;
        int sum1=0;
        while(n!=0) {
        	int m=n%10;
        	sum1+=m;
        	n=n/10;
        }
        
        System.out.println(sum1);
	
	
	for(int i=1;i<=5;i++) {
		for(int k=i;k<=5;k++) {
			System.out.print(" ");
		}
		for(int j=1;j<=(2*i-1);j++) {
			System.out.print("*");
		}
		System.out.println();
	}
	
	
	
}
}

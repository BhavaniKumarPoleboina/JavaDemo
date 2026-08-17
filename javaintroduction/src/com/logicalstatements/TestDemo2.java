package com.logicalstatements;

import java.util.Scanner;

public class TestDemo2 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your salary:");
		double sal = sc.nextDouble();
		
		if(sal>2000000) {
			System.out.println("okay,your profile is shortlisted");
			System.out.println("Enter a properties cost:");
			double props=sc.nextDouble();
			if(props>10000000) {
				System.out.println("okay we will get back to you");
				
				
				
			}
		}
	}

	

}

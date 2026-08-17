package com.logicalstatements;

public class PrimeNum {

	public static void main(String[] args) {
		int b=4;
		int count=0;
		for(int i=1;i<=b;i++) {
			if(b%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("it is prime number");
		}
		else {
			System.out.println("it is not prime number");
		}

	}

}

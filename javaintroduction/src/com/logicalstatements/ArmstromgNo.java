package com.logicalstatements;

import java.util.Scanner;

public class ArmstromgNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();

		boolean status = isArmstrong(n);
		if (status) {
			System.out.println("Given number is Armstrong");
		} else {
			System.out.println("Given Number is not a Armstrong");
		}

	}

	static boolean isArmstrong(int num) {
		boolean status = false;
		int temp = num;
		int r = 0, count = 0;
		int sum = 0;

		while (temp != 0) {
			temp = temp / 10;
			count++;
		}
		
		temp = num;
		
		while (temp != 0) {
			r = temp % 10;
			sum = sum +(int)Math.pow(r,count);
			temp /= 10;
		}
		if (num == sum) {
			status = true;
		}
		return status;
	}

}

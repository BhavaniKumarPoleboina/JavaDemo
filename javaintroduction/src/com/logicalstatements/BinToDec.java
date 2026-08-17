package com.logicalstatements;

import java.util.Scanner;

public class BinToDec {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Binary Number:");
		int num = sc.nextInt();
		int r = 0, sum = 0, i = 0;
		while (num > 0) {
			r = num % 10;
			sum += r * Math.pow(2, i);
			num = num / 10;
			i++;
		}
		System.out.println(sum);

	}

}

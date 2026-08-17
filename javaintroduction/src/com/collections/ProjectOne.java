package com.collections;

import java.util.Scanner;

public class ProjectOne {

	public static void main(String[] args) {
		System.out.println("***********************************************************");
		System.out.println("****************Guess Number****************");
		final String red = "\u001B[31m";
		final String black = "\u001B[30m";
		final String ANSI_GREEN = "\u001B[32m";
		double a = Math.floor(Math.random() * 1000);
		int rand = (int) a;
		System.out.println(rand);

		Scanner sc = new Scanner(System.in);
		int chance = 2;
		for (int i = 0; i < 3; i++) {
			System.out.println(black + "Enter a guess the number in between 1 and 1000:");
			int gues = sc.nextInt();

			if (rand == gues) {
				System.out.println(ANSI_GREEN + "Your win!!");
				break;
			} else {
				System.out.println(red + "Incorrect Guess Number!! Try Again, You Have " + chance + " chance");
				if (i == 2) {
					System.out.println(ANSI_GREEN + "Game Over! The corrected Number is :" + rand);
				}
				chance--;
			}
		}

	}

}

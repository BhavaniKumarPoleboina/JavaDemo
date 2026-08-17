package com.logicalstatements;

public class Ternary {
	Ternary() {
		System.out.println("No arg consstructors");
	}

	public void t1() {
		System.out.println("Method1");
	}

	public static void main(String[] args) {
		int n1 = 100;
		int n2 = 200;
		int max;
		max = n1 > n2 ? n1 : n2;
		System.out.println(max);
		new Ternary().t1();
		new Ternary();
		int[] a = { 1, 2, 3, 4, 5, 6 };
		int sum = 0;
		int i;
		for (i = 0; i <= 5; i++) {
			System.out.print(i + " ");

		}
		int j=10;
		for (; j < 15; System.out.print(j + " ")) {
			j++;
		}	System.out.print(j);

	}

}

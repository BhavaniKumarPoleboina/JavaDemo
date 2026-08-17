package com.java8;

import java.util.function.BiFunction;

public class BiFunct {

	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> b = (x, y) -> {
			return x * y;
		};
		System.out.println(b.apply(89, 3));

	}

}

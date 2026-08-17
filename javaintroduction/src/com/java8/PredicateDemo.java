package com.java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredicateDemo {

	public static void main(String[] args) {
		Predicate<Integer> l = (x) -> x % 2 == 0;
		System.out.println(l.test(9));

		Function<Integer, Integer> f = (x) -> x * x;
		System.out.println(f.apply(900));

		Consumer<Integer> c = (n) -> {
			if (n % 2 == 0) {
				System.out.println("Given Number is Even Number");
			} else {
				System.out.println("Given number is an odd number");
			}
		};
		c.accept(10);

		Supplier<String> s = () -> {
			String otp="";
			for(int i=0;i<5;i++) {
				otp+=(int)(Math.floor(Math.random()*10));
			}
			
			return otp;
		};
		System.out.println(s.get());

	}

}

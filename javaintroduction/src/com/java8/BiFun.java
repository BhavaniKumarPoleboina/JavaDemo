package com.java8;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

public class BiFun {

	public static void main(String[] args) {
		BiPredicate<Integer, Integer> bp = (s1, s2) -> s1 == (s2);
		System.out.println(bp.test(5, 77));

		BiFunction<Integer, Integer, Integer> bf = (s, s1) -> s * s1;
		System.out.println(bf.apply(90, 9));

		BiConsumer<String, String> bc = (s, s1) -> System.out.println(s.concat(s1));
		bc.accept("Bhavani", "Kumar");

		Predicate<String> p = (i) -> i.length() > 5;

		Predicate<String> p1 = (i) -> i.startsWith("J");
		System.out.println(p.and(p1).test("Java"));

		System.out.println(p.or(p1).test("JavaIs"));

		Predicate<String> p3 = (i) -> i.length() < 5;
		System.out.println(p3.negate().test("srikanth"));

		Function<Integer, Integer> f = (i) -> i * 10;

		Function<Integer, Integer> f1 = (i) -> i * 20;
		System.out.println(f.andThen(f1).apply(5));
		
		System.out.println(f.compose(f1).apply(10));

	}

}

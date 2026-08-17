package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaDemo8 {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(29, 10, 12, 11, 9, 2, 8, 6, 4, 5);

		List<Integer> l2 = l.stream().filter(i -> i % 2 == 0).map(i -> i * 2).collect(Collectors.toList());
		System.out.println(l2);

		Optional<Integer> l3 = l.stream().min((i1, i2) -> i1.compareTo(i2));
		System.out.println("Minimun Number:" + l3);
		Optional<Integer> l4 = l.stream().max((i1, i2) -> i1.compareTo(i2));
		System.out.println("Maximum Number:" + l4);

		/*
		 * Stream<String> ss = Stream.of("j2ee", "j2se", "Framework", "Vcube");
		 * ss.forEach(System.out::println);
		 */

		List<Integer> ll = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		List<Integer> ll1 = ll.stream().filter(i -> i % 2 == 0).map(i -> i * 2).collect(Collectors.toList());

		System.out.println(ll1);
		int l22 = ll.stream().filter(i -> i % 2 == 0).map(i -> i * 2).reduce(0, Integer::sum);
		System.out.println(l22);

		int sum2 = l.stream().filter(n -> n % 2 == 0).map(n -> n * 2).reduce(0, Integer::sum);
		System.out.println(sum2);
		System.out.println("**********************");
		Stream<Integer> sl = Stream.of(89, 99, 100, 80, 17, 16, 10);
		sl.forEach(System.out::println);

	}

}

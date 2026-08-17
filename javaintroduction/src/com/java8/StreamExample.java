package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamExample {

	public static void main(String[] args) {
		List<Integer> l1 = Arrays.asList(10, 20, 28, 19, 100, 2, 21, 23, 17, 29);

		Stream<Integer> s = l1.stream();
		Stream<Integer> s1 = s.filter(i -> i % 2 == 0);
		List<Integer> l2 = s1.collect(Collectors.toList());
		System.out.println(l1);
		System.out.println(l2);
		List<Integer> l3 = l1.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
		System.out.println(l3);

		int[] a = { 29, 20, 20, 45, 66, 677, 77, 89, 80 };

		List<Integer> m = Arrays.stream(a).boxed().collect(Collectors.toList());

		List<Integer> m1 = m.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println("Even Numbers:" + m1);

		List<String> s12 = Arrays.asList("bhavani", "jaswanth", "bezawada", "bhargav", "siva", "ashok");
		List<String> s23 = s12.stream().filter(i -> i.startsWith("b")).collect(Collectors.toList());
		System.out.println(s23);

		List<String> s13 = Arrays.asList("bhavani", "jaswanth", "bezawada", "bhargav", "siva", "ashok");
		List<String> s24 = s13.stream().filter(i -> i.length() > 5).sorted((i1, i2) -> i2.compareTo(i1))
				.collect(Collectors.toList());
		System.out.println(s24);

		List<String> s14 = Arrays.asList("Bhavani", "Jaswanth", "Bezawada", "Bhargav", "siva", "Ashok");
		List<String> s25 = s14.stream().filter(i -> Character.isUpperCase(i.charAt(0))).sorted()
				.collect(Collectors.toList());
		System.out.println(s25);

		// number palindrome
		List<Integer> rev = Arrays.asList(133, 131, 141, 178, 891, 909);
		List<Integer> palindromes = rev.stream().filter(i -> {
			int original = i;
			int rev1 = 0;

			while (i != 0) {
				int as = i % 10;
				rev1 = (rev1 * 10) + as;
				i = i / 10;
			}

			return original == rev1;
		}).collect(Collectors.toList());

		System.out.println("Palindrome numbers: " + palindromes);

		// String palindrome
		List<String> palindr = Arrays.asList("radar", "radar", "noon", "madam", "wow", "mom", "hydra", "intern");
		List<String> palindrome = palindr.stream().filter(a1 -> {

			String original = a1;
			String rev1 = "";
			for (int i = a1.length() - 1; i >= 0; i--) {
				rev1 += a1.charAt(i);
			}
			return original.equals(rev1);

		}).sorted().distinct().collect(Collectors.toList());
		System.out.println("Palindrome String:" + palindrome);
		System.out.println("Count of palindrome String:" + palindrome.stream().count());
	}

}

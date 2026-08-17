package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapExamples {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1900, 1000, 1100, 1002, 1790, 1500);
		List<Integer> m = l.stream().map(i -> i + 200).collect(Collectors.toList());
		System.out.println(m);

		List<String> s12 = Arrays.asList("bhavani", "jaswanth", "bezawada", "bhargav", "siva", "ashok");
		List<String> m1 = s12.stream().map(i -> i.toUpperCase()).collect(Collectors.toList());
		System.out.println(m1);
	}

}

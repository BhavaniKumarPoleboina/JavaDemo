package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

interface stream {
	int add(int a, int b);
}

public class StreamExampl1 {

	public static void main(String[] args) {
		List<Character> s = Arrays.asList('c', 'x', 'c', 's', ' ');
		List<Character> m = s.stream().filter(c -> !Character.isWhitespace(c)).collect(Collectors.toList());
		System.out.println(m);
		stream n = (a, b) -> {
			return a + b;
		};
		System.out.println(n.add(20, 10));

		List<Integer> l = Arrays.asList(10, 10, 1, 9, 8, 20, 222,11,13,14,17,19);
		l.stream().map(r -> r + " ").filter(p -> p.startsWith("1")).forEach(System.out::println);
		 Optional<Integer> maxValue = l.stream().max((n1, n2) -> n1.compareTo(n2));
        System.out.println(maxValue.get());	
        
        
       int re= l.stream().reduce(0,(a,b)->a+b);
       System.out.println("sum:"+re);        
	}

}

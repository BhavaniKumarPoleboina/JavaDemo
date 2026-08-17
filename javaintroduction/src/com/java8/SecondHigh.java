package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SecondHigh {

	public static void main(String[] args) {
		List<Integer> l2=new ArrayList<Integer>();
		List<Integer> l4=Arrays.asList(90,99,99,98);
		l2.add(10);
		l2.add(2);
		l2.add(1);
		l2.add(18);
		
		l2.add(1);
		l2.add(8);
		 Optional<Integer>a =l2.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println(a.get());
	}

}

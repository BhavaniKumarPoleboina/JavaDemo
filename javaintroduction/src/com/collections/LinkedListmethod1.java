package com.collections;

import java.util.LinkedList;

public class LinkedListmethod1 {

	public static void main(String[] args) {
		LinkedList l=new LinkedList<>();
		
		l.add(100);
		l.add(99);
		l.add(98);
		l.add(97);
		l.add(96);
		l.add(95);
		l.addFirst(101);
		l.addLast(103);
		l.add(1, 2222);
		System.out.println(l.getFirst());
		System.out.println(l.getLast());
		System.out.println(l.getClass());
		System.out.println(l);
		l.removeFirst();
		l.removeLast();
		l.remove(l.indexOf(99));
		System.out.println();
		System.out.println(l);

		
	}

}

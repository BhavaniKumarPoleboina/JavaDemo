package com.collections;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.Vector;

public class LinkedListPrac {

	public static void main(String[] args) {

		LinkedList ll = new LinkedList<>();

		ll.add(100);
		ll.add(101);
		ll.add(102);
		ll.add(103);
		ll.add(104);
		ll.add(105);
		ll.addFirst(99);
		ll.addLast(106);
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());

		System.out.println(ll);
		ll.removeFirst();
		ll.removeLast();
		System.out.println(ll);

		Vector<Integer> v = new Vector<>();

		v.addElement(188);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		v.addElement(291);
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
		v.removeElement(291);
		v.set(1, 1111);
		v.setElementAt(22, 3);
		System.out.println(v.elementAt(1));
		v.insertElementAt(7777, 2);
		System.out.println(v);
		System.out.println(v.capacity());
		System.out.println(v.size());

		Set s1 = new HashSet<>(v);
		s1.add("bhavani");
	
		System.out.println("HashSet:" + s1);

		SortedSet d = new TreeSet();
		d.add(1000);
		d.add(999);
		d.add(998);
		d.add(997);
		d.add(1001);
		System.out.println(d);
		System.out.println(d.first());
		System.out.println(d.last());
		System.out.println(d.headSet(999));
		System.out.println(d.tailSet(999));
		System.out.println(d.subSet(997,1000));
		 
		TreeSet ts=new TreeSet<>();
		
		ts.add(320);
		ts.add(100);
		ts.add(200);
		ts.add(300);
		Object value=ts.ceiling(200);
		System.out.println("Ceiling:"+value);
		System.out.println(ts.pollFirst());
		System.out.println(ts.pollLast());
		System.out.println(ts);
		
		
		Collection c1=new PriorityQueue<>();
		c1.add('m');
		c1.add('r');
		c1.add('a');
		c1.add('v');
		c1.add('b');
		c1.add('c');
	
		System.out.println(c1);
		
		
	}
}

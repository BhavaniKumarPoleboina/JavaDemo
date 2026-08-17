package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListDemo {

	public static void main(String[] args) {
		List l=new ArrayList<>();
		List l1=Arrays.asList(10,200,20,30);
		
		System.out.println(l1.contains(10));
		System.out.println(l.hashCode());
		System.out.println(l1.hashCode());
		
		ListIterator itr=l1.listIterator();
		while(itr.hasNext()) {
			System.out.print(itr.next() + " ");
		}
		while(itr.hasPrevious()){
			System.out.println(itr.previous());
		}
		
		l.add(null);
		l.add(null);
		l.add(null);
		System.out.println(l);
		

	}

}

package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListMethods1 {

	public static void main(String[] args) {
		List<Object> l=new ArrayList<>();
		
		l.add(100);
		l.add(101);
		l.add(102);
		l.add(103);
		l.add(104);
		l.add(105);
		l.add(106);
		l.add(2,107);
		System.out.println(l);
		System.out.println(l.contains(106));
		
		System.out.println(l.isEmpty());
		
	    System.out.println(l.hashCode());
	    
	    System.out.println(l.remove(l.indexOf(100)));
	    
		System.out.println(l);
		
		
		System.out.println(l.size());
		
		List l1=new ArrayList<>();
		List l2=new ArrayList<>();
	    l1.add(101);
	    l1.add(102);
	    l1.add(103);
	    l1.add(104);
//	    l1.add(1000);
	    
	    System.out.println(l1);
	    
	    l2.addAll(l1);
	    System.out.println(l2);
	    
	    System.out.println(l.containsAll(l1));
	    
	    System.out.println(l.removeAll(l1));
	    
	    System.out.println(l);
	    
	    l.set(1, 100);
	    System.out.println(l);
	    
	    System.out.println(l.get(2));
	    
	    l.add(100);
	    l.add(100);
	    l.add(100);
	    l.add(100);
	    l.add(100);
	    System.out.println(l);
	    System.out.println(l.lastIndexOf(100));
	    
	    System.out.println(l.subList(1, 6));
	    
	    
	
	    ListIterator ll=l.listIterator();
	    while(ll.hasNext()) {
	    	System.out.println(ll.next());
	    }
	    
	    System.out.println("*************************************");
	    
	    
	    
	    while(ll.hasPrevious()) {
	    	System.out.println(ll.previous());
	    	
	    }
	    
	    
		
	
		
		
		

	}

}

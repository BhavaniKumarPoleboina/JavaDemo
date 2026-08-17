package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Vector;

public class SetMethods1 {

	public static void main(String[] args) {
		List l=new ArrayList<>();
		l.add(100);
		l.add(120);
		l.add(130);
		l.add(180);
		l.add(100);
		l.add(100);
		l.add(100);
		l.add(100);
		System.out.println(l);
		
		Set s=new HashSet<>(l);
		System.out.println(s);
		
		Collection<Object> a=new HashSet<>();
		
		a.add(100);
		a.add('a');
		a.add("string");
		a.add(78);
		a.add(78);
		System.out.println(a); 
		
		Vector v=new Vector<>();
		v.add(100);
		v.add(200);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);           
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		v.addElement(123);
		System.out.println(v.capacity());
		System.out.println(v.size());

		System.out.println(v);
		
		System.out.println(v.elementAt(3));
		
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
		
		v.removeElement(100);
		v.removeElementAt(0);
		
		System.out.println(v);
	
		
		
		
		

	}

}

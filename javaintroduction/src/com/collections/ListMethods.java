package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class ListMethods {

	public static void main(String[] args) {
		List<Object> l1 = new ArrayList<>();

//boolean add(object o): Add the element at the end of the element
		l1.add(110);
		l1.add("Bhavani");
		l1.add("Poleboina");
		l1.add(100.03);

		System.out.println(l1);

//boolean add(index,object o):insert the specified element at the specific position in the list.
		l1.add(1, "Kumar");
		System.out.println(l1);

		List<Object> l2 = new ArrayList<>();

//boolean addAll(Collection c): Add the collection elements into a another collection.
		l2.addAll(l1);
		System.out.println(l2);

//boolean addAll(index, Collection c):Inserts all of the elements in the specified collection into this list at the specified position 
		l2.addAll(3, l1);
		System.out.println(l2);

		List<Object> l3 = new ArrayList<>();
		l3.add(100);
		l3.add(110);
		l3.add(150);
		l3.add(200);
		l3.add(243);
		l3.add(3);
		l3.add(5);
		l3.add(100);
		System.out.println(l3);

//void clear(): remove the all the elements from the List.
//		l3.clear();
//		System.out.println(l3);

//boolean contains(Object o):return True if this collection contains specified element.	
		System.out.println(l3.contains(100));

//boolean containsAll(Collection c):Returns true if this list contains all of the elements of the specified collection.
		System.out.println(l1.containsAll(l3));

///boolean equals(Object o):return true if this list contains specified element.

		System.out.println(l1.equals("Bhavani"));

//int get(index i):Return elements at the specified position in list
		System.out.println(l3.get(2));

//int hashcode(): return the hash values of the list.
		System.out.println(l3.hashCode());

//int indexOf(object o):return the index value of specified element in list.
		System.out.println(l3.indexOf(100));

//boolean isEmpty(): return true if the list is empty.
		System.out.println(l3.isEmpty());

//int lastIndexOf(object o): return last index of the specified element in the list.
		System.out.println(l3.lastIndexOf(100));

		System.out.println("**************************************");

//ListIterator<E> listIterator():Returns a list iterator over the elements in this list (in proper sequence).
		ListIterator<Object> l = l1.listIterator(2);

// boolean hasNext():Returns true if this list iterator has more elements when traversing the list in the forward direction.
		while (l.hasNext()) {
//E next():Returns the next element in the list and advances the cursor position
			System.out.println(l.next());
		}

		System.out.println("************************************");
//boolean hasPrevious():Returns true if this list iterator has more elements when traversing the list in the reverse direction
		while (l.hasPrevious()) {
//previous():Returns the previous element in the list and moves the cursor position backwards.
			System.out.println(l.previous());
		}
		System.out.println(l3.remove("Bhaavni"));
		
		
		//
		System.out.println(l3.remove(2));
		System.out.println(l3);
		
		List l4=new ArrayList<>();
		l4.add(100);
		l4.add(110);
		l4.add(150);
		l4.add(2);
//removeAll(collection c):Removes from this list all of its elements that are contained in the specified collection
//		System.out.println(l3.removeAll(l4));
//		System.out.println(l3);
		
//boolean retainAll(Collection c):	Retains only the elements in this list that are contained in the specified collection
		System.out.println(l3.retainAll(l4));
	
//set(index,element):Replaces the element at the specified position in this list with the specified element
		l4.set(2, 10000);
		System.out.println(l4);

		
//size():return the size of the list.
		System.out.println(l4.size());
		
		
//toArray():convert the list into array.
	 Object[] o2=l4.toArray();
	 for(int i=0;i<o2.length;i++) {
		 System.out.println(o2[i]);
		 
	 }
	 
	Collections.sort(l4);
	System.out.println(l4);
	 
		

		
		
		
	}
}


package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionMethods {

	public static void main(String[] args) {
		Collection<String> c = new ArrayList<>();
		// add():This methods add specified element into collection
		c.add("india");
		c.add("USA");
		c.add("UK");
		c.add("London");
		c.add("Australia");
		c.add("Guntur");
		System.out.println(c);
		Collection<String> c1 = new ArrayList<>();
		c1.add("Guntur");
		c1.add("Bapatla");
		c1.add("Prakasam");
		Collection<String> c3 = new ArrayList<>();
		c3.add("Guntur");
		c3.add("Bapatla");
		c3.add("Prakasam");

//		c1.clear();  this method is remove the all element from the collections.
//		c1.removeAll(c1);  // this method is remove the all the element from the collection
//		c.removeAll(c1);
		System.out.println(c);
//		System.out.println(c1.remove("Guntur"));// return true if the specified element remove from the collection.
		System.out.println(c1);
		System.out.println(c1.contains("Bapatla"));
		System.out.println(c1.containsAll(c3));

	}

}

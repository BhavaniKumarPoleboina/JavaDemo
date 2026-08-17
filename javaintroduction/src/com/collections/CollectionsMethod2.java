package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionsMethod2 {

	public static void main(String[] args) {
		Collection c = new ArrayList<>();
		// add() is used to add the element into a collection.
		c.add("BEC");
		c.add("Vijayawada");
		c.add("Guntur");
		c.add(90);
		c.add(100);

		System.out.println(c);

		Collection c1 = new ArrayList<>();
		// addAll(collection c) : it takes a collections as argument that collection
		// data add into another collection.
		c1.addAll(c);
		System.out.println(c1);
		// clear():remove the all element from this collection.
		c1.clear();
		System.out.println(c1);

		// contain(element): return true if this collection contains specified element.
		System.out.println(c.contains("BEC"));

		Collection c3 = new ArrayList<>();
		c3.add("BEC");
		c3.add("Vijayawada");
		c3.add("Guntur");

		System.out.println(c3);
		// containsAll(collection c): return True if this collection contains specified
		// collection elements
		System.out.println(c.containsAll(c3));

		// equals(collection): return true if this collection equals with specified
		// collection.
		System.out.println(c.equals(c3));

		// hashcode():return hashcode value for this collection.
		System.out.println(c.hashCode());

		// isEmpty(): return true if this collection is empty.
		System.out.println(c.isEmpty());

		// toArray(): convert the collections into array.
		Object[] s = c3.toArray();
		System.out.println(s);
		for (int i = 0; i < s.length; i++) {
			System.out.print(s[i] + " ");
		}
		System.out.println();
		System.out.println(c.size());

		// remove(element) :return true if specified element remove from this
		// collection.
		System.out.println(c.remove("Guntur"));

		// boolean: removeAll(Collection c):Removes all of this collection's elements
		// that are
		// also contained in the specified collection
//		c3.removeAll(c3);
		System.out.println(c3);

		// retainAll(collection<> c):Retains only the elements in this collection that
		// are contained in the specified collection
		System.out.println(c3.retainAll(c));
//		Iterator:
//		1.We can apply the iterator concept for any collection object hence it is universal cursor.
//		2.By using iterator we can perform both read and remove operations.
//		We can create iterator object by using iterator() method of collection interface.
//		      public Iterator iterator();
//		Example:
//		Iterator itr=c.iterator();
//		Where c is any collection object.
//		Methods:
//		Iterator interface defines the following three methods:
//		1.Public boolean hasNext():Returns true if the iteration has more elements.
//		2.Public Object Next():Returns the next element in the iteration.
//		3.public void remove():Removes from the underlying collection the last element returned by this iterator
//		Difference between the Enumeration and iterator.
//		Enumeration can have only reading capabilities.
//      Iterator can have a reading and removing capabilities
//      Limitation:
//      Only forward Direction.
//      Using the iterator Method you can perform either read or remove operation
//      Note:To Overcome above limitation of iterator we should go for ListIterator.
//
//
//
//
//
//		 iterator():Returns an iterator over the elements in this collection.
		Iterator itr = c.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		Collection c10 = new ArrayList<>();
		for (int i = 0; i <= 10; i++) {
			c10.add(i);
		}
		System.out.println(c10);

		Iterator itr1 = c10.iterator();
		System.out.println(itr1.getClass());
		while (itr1.hasNext()) {
			int i = (int) itr1.next();
			if (i % 2 == 0) {
				continue;
			} else {
				itr1.remove();
			}
		}
		System.out.println(c10);
		//size(): return size of the collections.
		System.out.println(c10.size());

	}

}

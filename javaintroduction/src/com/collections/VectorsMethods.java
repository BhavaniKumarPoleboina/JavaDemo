package com.collections;

import java.util.Date;
import java.util.Stack;
import java.util.Vector;

public class VectorsMethods {

	public static void main(String[] args) {
		Vector<Object> v=new Stack<>();
		//default capacity of vector is a 10.
		System.out.println(v.capacity());
		
		v.add(100);
		v.add(1);
		v.add(2);
		v.add(10);
		v.add(1000);
		System.out.println(v);
		System.out.println(v.size());
		System.out.println(v.capacity());
		
		v.addElement(1002);
		System.out.println(v.clone());
		System.out.println(v);
		System.out.println(v.firstElement());
		
		
		
		
		Stack<Object> v2=new Stack<>();
		
		//empty():tests if the stack is empty
		System.out.println(v2.empty());
		
		
		//push():Pushes an item onto the top of this stack.
		v2.push(29);
		v2.push(70);
		v2.push(11);
		v2.push(12);
		v2.push(7);
		System.out.println(v2);
		
		
		//pop():remove the element at the top of the stack
		v2.pop();
		System.out.println(v2);
		
		
		//int search(Object o):Returns the 1-based position where an object is on this stack.
		System.out.println(v2.search(70));
		
		
		
		//peek():Looks at the object at the top of this stack without removing it from the stack.
		System.out.println(v2.peek());
		
		
		
		
		
		
		
		
		

	}

}

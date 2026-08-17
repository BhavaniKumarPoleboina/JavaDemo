package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class QueueMethod1 {

	public static void main(String[] args) {
	
		Queue q1=new LinkedList<>();
		
		q1.add(100);
		q1.add(200);
		q1.add(1000);
		System.out.println(q1.peek());
		System.out.println(q1.element());
		System.out.println(q1.poll());
		System.out.println(q1.offer(10000));
		q1.remove();
		
		
		
		System.out.println(q1);
		
	}

}

package com.collections;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class TreesetDemo {

	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();
		ts.add(120);
		ts.add(20);
		ts.add(100);
		ts.add(10);
		ts.add(300);
		ts.add(130);
		System.out.println(ts.first());
		System.out.println(ts.last());
		System.out.println(ts.headSet(100));
		System.out.println(ts.tailSet(100));
		System.out.println(ts.ceiling(100));
		System.out.println(ts.floor(200));
		System.out.println(ts.pollFirst());
		System.out.println(ts.pollLast());

		Queue<Integer> q = new PriorityQueue<>();
		System.out.println(q);
		q.add(120);
		q.offer(200);
		q.offer(100);
		q.offer(1200);
		System.out.println(q.peek());
		System.out.println(q.poll());
		System.out.println(q);

		Map<Integer, Integer> m = new HashMap<>();

		m.put(10, 20);
		m.put(20, 30);
		m.put(30, 40);
		m.put(40, 50);
		System.out.println(m);

		System.out.println(m.containsKey(20));
		System.out.println(m.containsValue(30));
		System.out.println(m.remove(30));
		System.out.println(m);

		System.out.println(m.get(20));
		Set<Entry<Integer, Integer>> entries = m.entrySet();
		for (Entry<Integer, Integer> entry : entries) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}

		int[] an = { 20, 20, 10, 20, 10, 50, 20 };
		Map<Integer, Integer> m1 = new HashMap<>();
		for (int i = 0; i < an.length; i++) {
			int m3 = an[i];
			if (m1.containsKey(m3)) {
				m1.put(m3, m1.get(m3) + 1);
			} else {
				m1.put(m3, 1);
			}
		}
		System.out.println(m1);
		Set<Entry<Integer, Integer>> en = m1.entrySet();
		for (Entry<Integer, Integer> e : en) {
			if (e.getValue() >= 2) {
				System.out.println(e.getKey());
			}
		}
		m1.replace(20, 10);
		System.out.println(m1);
		System.out.println(m1.keySet());
		System.out.println(m1.values());
	}

}

package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ArrayDuplicate {

	public static void main(String[] args) {
		int[] arr= {100,100,299,2999,1111};
		
		Map<Integer,Integer> map=new HashMap<>();
		
		for(int i=0; i<arr.length;i++) {
			int a=arr[i];
			if(map.containsKey(a)) {
				map.put(a, map.get(a)+1);
			}
			else {
				map.put(a, 1);
			}
		}
		
		System.out.println(map);
		
		
		Set<Entry<Integer,Integer>> map1=map.entrySet();
		for(Entry<Integer,Integer> a1:map1)
		{
			System.out.println(a1.getKey() + " : " + a1.getValue());
		}
	}

}

package com.dsa;

import java.util.HashMap;
import java.util.List;

public class UniquePaths {
	
	
	private static int countPath(int m,int n) {
		return countPath(0,0,m,n,new HashMap<>());
	}
	
	private static int countPath(int r,int c,int m, int n,HashMap<List<Integer>, Integer> memo) {
		if(r >= m || c >= n) {
			return 0;
		}
		if(r == m-1 && c == n-1) {
			return 1;
		}
		List<Integer> l=List.of(r,c);
		if(memo.containsKey(l)) {
			return memo.get(l);
		}
		int rightway=countPath(r+1,c,m,n,memo);
		int downway=countPath(r,c+1,m,n,memo);
		int result=rightway+downway;
		memo.put(l, result);
		return result;
	  }

	public static void main(String[] args) {		
		int m=4,n=3;
		System.out.println(countPath(m,n));

	}

}

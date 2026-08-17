package com.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MaxPathSum {
	
	
	static int maxPathSum(List<List<Integer>> grid) {
		return maxPathSum(0,0,grid,new HashMap<>());	
	}
	
	
	static int maxPathSum(int r,int c ,List<List<Integer>> grid, Map<List<Integer>, Integer> memo) {
		
		if(r>= grid.size() || c >= grid.get(0).size()) {
			return Integer.MIN_VALUE;
		}
		
		if(r == grid.size()-1 && c == grid.get(0).size()-1) {
			return grid.get(r).get(c);
		}
		
		List<Integer> l=List.of(r,c);
		if(memo.containsKey(l)) {
			return memo.get(l);
		}
		
		
		int right=maxPathSum(r,c+1,grid,memo);
		int down=maxPathSum(r+1,c,grid,memo);
		
		int result=grid.get(r).get(c)+Math.max(right, down);
		
		memo.put(l,result);
		
		System.out.println(memo);
		
		
		return result;
		   
		
		
		
		
	}
	
	public static void main(String[] args) {
		
		List<List<Integer>> grid = Arrays.asList(
		        Arrays.asList(5, 3, 2),
		        Arrays.asList(1, 9, 1),
		        Arrays.asList(1, 2, 6));
            
		    System.out.println("Maximum Path Sum: " + maxPathSum(grid)); 
	}
}

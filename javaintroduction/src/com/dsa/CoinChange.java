package com.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CoinChange {
	
	
	private static int coincount(int n,List<Integer> coins,Map<Integer,Integer> memo) {
		
		
		if(n==0) {
			return 0;
		}
		if(n<0) {
			return -1;
		}
		
		
		if(memo.containsKey(n)) {
			return memo.get(n);
		}
		
		int minCoins=-1;
		for(int coin:coins) {
			int subAmount=n-coin;
			
			int subCoins=coincount(subAmount,coins,memo);
			if(subCoins !=-1) {
				int numCoins=subCoins+1;
				if(numCoins < minCoins || minCoins ==-1) {
					minCoins=numCoins;
				}
				
			}
		}
		
		memo.put(n,minCoins);
		System.out.println(memo);
		return minCoins;
		
		
	}

	public static void main(String[] args) {
		
		int n=4;
		List<Integer> coins=Arrays.asList(1,2,3);
		System.out.println(coincount(n,coins,new HashMap<>()));

	}

}

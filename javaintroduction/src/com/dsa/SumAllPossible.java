package com.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SumAllPossible {

    public static void main(String[] args) {
        int n = 5;
        List<Integer> numbers = Arrays.asList(1, 2, 4);
        
        List<List<Integer>> combinations = sumAP(n, numbers, new HashMap<>(), new ArrayList<>(), new ArrayList<>());
        
        System.out.println(combinations);
    }

    private static List<List<Integer>> sumAP(int n, List<Integer> numbers, Map<Integer, List<List<Integer>>> memo, List<Integer> currentCombination, List<List<Integer>> allCombinations) {
        if (n == 0) {
            allCombinations.add(new ArrayList<>(currentCombination));
            return allCombinations;
        }

        if (n < 0) return allCombinations;

        if (memo.containsKey(n)) {
            allCombinations.addAll(memo.get(n));
            return allCombinations;
        }

        for (int num : numbers) {
            currentCombination.add(num);
            sumAP(n - num, numbers, memo, currentCombination, allCombinations);
            currentCombination.remove(currentCombination.size() - 1); // backtrack
        }

        memo.put(n, new ArrayList<>(allCombinations));
        return allCombinations;
    }
}

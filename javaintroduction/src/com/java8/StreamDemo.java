package com.java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamDemo {

	public static void main(String[] args) {
		List<Integer> l=Arrays.asList(10,20,19,16,15);
		l=l.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(l);
		
		
		List<String> ls=Arrays.asList("KIA","TOYOTA","TATA","VW","SKODA");
		List<String> l1=ls.stream().map(n->n.toLowerCase()).collect(Collectors.toList());
        System.out.println(l1);
        
        
        //filter and map combination
        List<Integer> l2=Arrays.asList(1,3,4,5,2,6,10,2,3,4);
        
        //distinct
        List<Integer> l3=l2.stream().distinct().collect(Collectors.toList());
        System.out.println(l3);
        
        
        List<Integer> l4=l2.stream().collect(Collectors.toList());
        System.out.println(l4);
        
        //count
        long an=l2.stream().count();
        System.out.println(an);
        
        //limit
        List<Integer> ln=l2.stream().limit(2).collect(Collectors.toList());
        System.out.println(ln);
        
        
        //min
        Optional<Integer> a=l2.stream().min((n1,n2)-> {
        	return n1.compareTo(n2);});
        
        System.out.println(a.get());
        
        
        //max
        Optional<Integer> max=l2.stream().max((n1,n2)->{return n1.compareTo(n2);});
        System.out.println(max.get());
        
        //reduce
        List<String> s=Arrays.asList("A","B","C","D","1","2","3");
        Optional<String> s1=s.stream().reduce((value,accumalator)->{
        	return value+accumalator;
        });
        
        System.out.println(s1.get());
        
        
        List<Integer> l10=l2.stream().sorted(Collections.reverseOrder()).distinct().collect(Collectors.toList());
        System.out.println(l10);
        
        l2.stream().limit(3).forEach(System.out::println);
        
        
        
        
        int n = 4; // Number of rows in the top section

        
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n - 1; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i * 2; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

       
        for (int i = n - 2; i > 0; i--) {
         
            for (int j = n -1 ; j >= i; j--) {
                System.out.print(" ");
            }
            
            for (int j = 0; j < i * 2 - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        
        
	}

}

package practices;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class NonRepeatingChar {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an String:");
		String s=sc.next();
		
		HashMap<Character,Integer> ch=new HashMap<>();
		
		char[] c=s.toCharArray();
		for(char c1:c) {
			if(ch.containsKey(c1)) {
				ch.put(c1, ch.get(c1)+1);
			}
			else {
				ch.put(c1, 1);
			}
		}
		
		System.out.println(ch);
		
		for(Entry<Character, Integer> s1:ch.entrySet()) {
			if(s1.getValue()==1) {
				System.out.println(s1.getKey() +":"+s1.getValue());
			}
		}
		
		
		
		//rotate an array with nth positions
		
		
		
		
	}

}

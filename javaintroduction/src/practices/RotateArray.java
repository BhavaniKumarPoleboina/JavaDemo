package practices;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class RotateArray {

	public static void main(String[] args) {
		
		
		int[] n= {1,2,3,4,5};
		int a=n.length;
		int k=2;
		for(int i=0;i<k;i++) {
			int last=n[a-1];
			for(int j=a-1;j>0;j--) {
				n[j]=n[j-1];
			}
			n[0]=last;
			
		}
		
	for(int m:n) {
		System.out.print(m + " ");
	}
		
		
	
	
	
	TreeSet<Integer> t=new TreeSet<>();
	
	
	
	t.add(20);
	t.add(30);
	t.add(40);
	t.add(50);
	System.out.println(t);
	
	System.out.println(t.ceiling(40));
	System.out.println(t.floor(50));
	
	
	
	
	HashMap<Integer,Integer> h=new HashMap<>();
	h.put(1, 2);
	h.put(2, 3);
	h.put(3, 4);
	h.put(4, 5);
	h.put(5, 6);
	System.out.println(h);
	
    Set<Map.Entry<Integer,Integer>> entry=h.entrySet();
    for(Map.Entry<Integer,Integer> e:entry) {
    	System.out.println(e.getKey() + ":" + e.getValue());
    }
    System.out.println(h.keySet());
    System.out.println(h.values());
    System.out.println(h.get(3));
    System.out.println(h.getOrDefault(2, h.get(2)+1));
	
	
	
	}

}

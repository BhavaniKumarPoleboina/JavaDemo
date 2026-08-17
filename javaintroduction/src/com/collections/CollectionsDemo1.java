package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionsDemo1 {

	public static void main(String[] args) {
		Collection<String> ap=new ArrayList<>();
		ap.add("Prakasam");
		ap.add("Bapatla");
		ap.add("Kadapa");
		ap.add("Kurnool");
		ap.add("Guntur");
		System.out.println(ap);
		
//=========================================================================================
		Collection<String> ts=new ArrayList<>();
		ts.add("Warangal");
		ts.add("Karimnagar");
		ts.add("Adilabad");
		ts.add("Kodadha");
		ts.add("RangaReddy");
		System.out.println(ts);
		
//===============================================================================
		Collection<Object> india=new ArrayList<>();
		india.add(ap);
		india.add(ts);
		System.out.println(india);
		
		
		Collection<String> india1=new ArrayList<>();
		System.out.println(india1.add("india"));
		System.out.println(india1.add(String.valueOf(10)));
		
		
		

	}

}

package com.java8;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo1 {

	static final String OLD_FORMAT = "dd/MM/yyyy";
	static final String NEW_FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) throws ParseException {
		long min = System.currentTimeMillis();
		System.out.println(min);
		Date d1 = new Date(min);
		Date d2 = new Date();
		System.out.println(d1);
		System.out.println(d2);
		
		String s="123";
		int a=Integer.parseInt(s);
		System.out.println(a);
		
		String oldDate="25/12/2024";
		String newDate;
		SimpleDateFormat s1=new SimpleDateFormat(OLD_FORMAT);
		Date d3=s1.parse(oldDate);
		s1.applyPattern(NEW_FORMAT);
		
		newDate=s1.format(d3);
		System.out.println(newDate);
		
		
		SimpleDateFormat s5=new SimpleDateFormat(OLD_FORMAT);
		Date d4=s5.parse(oldDate);
		s5.applyPattern(NEW_FORMAT);
		newDate =s5.format(d4);
		System.out.println(newDate);
		
		
		
		
		
		
		

	}

}

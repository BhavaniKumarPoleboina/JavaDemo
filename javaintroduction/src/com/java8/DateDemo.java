package com.java8;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

//date api using java util 
//SimpleDateFormat is a concrete class for formatting andparsing dates in a locale-sensitive manner.
//It allows for formatting(date → text), parsing (text → date), and normalization.
public class DateDemo {
	static final String old_format="dd/MM/yyyy";
	static final String new_format="yyyy-MM-dd";
	

	public static void main(String[] args) throws ParseException {
		long millis=System.currentTimeMillis();
		System.out.println(millis);
        Date date=new Date(millis);
        Date date1=new Date();
        System.out.println(date);
        System.out.println(date1);
        
        
        String s="123";
        int s1=Integer.parseInt(s);
        System.out.println(s1+10);
        
        String oldDateString="12/08/2014";
        String newDateString;
        SimpleDateFormat sdf=new SimpleDateFormat(old_format);
        //string --> date
        Date d=sdf.parse(oldDateString);//text -date using parse methods
        sdf.applyPattern(new_format);
        
        newDateString =sdf.format(d);
        
        System.out.println("old date format:"+oldDateString);
        System.out.println("new Date Format:"+newDateString);
        
        
        
	}

}

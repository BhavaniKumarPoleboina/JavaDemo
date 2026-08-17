package com.java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateDemo2 {

	public static void main(String[] args) {
		LocalDateTime lt=LocalDateTime.of(2024, 10,10,10,12);
		System.out.println(lt);
		System.out.println("After 6 Months:"+lt.plusMonths(6));
		System.out.println("After 6 Months:"+lt.minusMonths(6));
		
		
		LocalDateTime ldt=LocalDateTime.now();
		System.out.println("current Date:"+ldt);
		int y=ldt.getYear();
		int m1=ldt.getDayOfMonth();
		int d=ldt.getMonthValue();
		System.out.printf("%d-%d-%d\n",d,m1,y);
		
		
		System.out.println("***************");
		int hr=ldt.getHour();
		int min=ldt.getMinute();
		int ss=ldt.getSecond();
		System.out.printf("%d:%d:%d\n",hr,min,ss);
		
		
		System.out.println("************");
		LocalDate ld=LocalDate.now();
		int y1=ld.getYear();
		int m2=ld.getDayOfMonth();
		int m3=ld.getMonthValue();
		System.out.printf("%d:%d:%d\n",y1,m2,m3);
		
		System.out.println("************");
		LocalTime lt1=LocalTime.now();
		int hr1=lt1.getHour();
		int min1=lt1.getMinute();
		int sec=lt1.getSecond();
		
		System.out.printf("%d:%d:%d\n",hr1,min1,sec);
		
		
		
		
		
		
		
		 
	}

}

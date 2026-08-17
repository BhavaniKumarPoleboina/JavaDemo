package com.java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class TimeDemo {

	public static void main(String[] args) {
		LocalDateTime l = LocalDateTime.of(2025, 12, 25, 10, 30);
		System.out.println(l);
		System.out.println("After 6 months:" + l.plusMonths(5));
		System.out.println("Before 6 months:" + l.minusMonths(5));

		LocalDate ld = LocalDate.now();
		int y = ld.getYear();
		int m = ld.getDayOfMonth();
		int d = ld.getMonthValue();
		System.out.println(y + "-" + m + "-" + d);
		System.out.printf("%d-%d-%d\n", y, m, d);

		LocalTime lt = LocalTime.now();
		int h1 = lt.getHour();
		int min = lt.getMinute();
		int sec = lt.getSecond();
		System.out.printf("%d-%d-%d", h1, min, sec);
	}

}

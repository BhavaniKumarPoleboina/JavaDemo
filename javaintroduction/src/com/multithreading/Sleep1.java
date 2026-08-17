package com.multithreading;

public class Sleep1{
	public static void main(String[] args) throws InterruptedException {
		for(int i=0;i<10;i++) {
			System.out.println("Slides -"+i);
			Thread.sleep(3000);
		}
	}
	
}

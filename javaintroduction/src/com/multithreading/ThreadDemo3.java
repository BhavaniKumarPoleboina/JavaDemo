package com.multithreading;

public class ThreadDemo3 extends Thread implements Runnable{

	public static void main(String[] args) {
		
		
		
		ThreadDemo3 t=new ThreadDemo3();
		//Thread t3=new Thread(t);
		t.start();
		
		for(int i=0;i<5;i++)
		    System.out.println("This is main methods!!"+i);
	}
		

	@Override
	public void run() {
		for(int i=0;i<4;i++)
		   System.out.println("Runnable Class!!" + i);
		
	}

}

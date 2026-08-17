package com.multithreading;



class Thread1 extends Thread{
	public void run() {
		for(int i=0;i<50;i++) {
			
			System.out.println("thread1:"+ i);
		}
	}
}
class Thread2 extends Thread{
	public void run() {
		for(int i=0;i<50;i++) {
			Thread.yield();
			System.out.println("Thread2:" + i);
			
		}
	}
}

public class ThreadYield {

	public static void main(String[] args) {
		
      Thread1 t=new Thread1();
      Thread2 t2=new Thread2();
      t.start();
      t2.start();
	}

}

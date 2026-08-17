package com.multithreading;


class Display{
	public synchronized void wish(String name) {
		for(int i=0;i<10;i++) {
			System.out.println("Good Morning:" +name);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			System.err.println(name);
		}
	  }
	}
}
class MyThread1 extends Thread{
	Display d;
	String name;
	MyThread1(Display d,String name){
		this.d=d;
		this.name=name;
	}
		public void run() {
			d.wish(name);	
		}
	
}

public class SynchronizeDemo {

	public static void main(String[] args) {
	 Display d=new Display();
     MyThread1 m=new MyThread1(d,"Dhoni");
     MyThread1 m1=new MyThread1(d,"NKR");
     MyThread1 m3=new MyThread1(d,"SURESH RAINA");
     m.start();
     m1.start();
     m3.start();
     
     
	}

}

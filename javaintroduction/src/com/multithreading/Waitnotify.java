package com.multithreading;

class ChildThread extends Thread{
	int total=0;
	public void run() {
		synchronized(this) {
			System.out.println("Child Thread starts Calculations");//2
			for(int i=0;i<15;i++) {
				total=total+1;
			}
			System.out.println("Child thread will give the notification");//3
			this.notify();
		}
	}
}
public class Waitnotify {
	

	public static void main(String[] args) throws InterruptedException {
	ChildThread ct=new ChildThread();
	ct.start();
    Thread.sleep(2000);
	synchronized(ct) {
	System.out.println("Main thread trying to call wait method");  //1
        ct.wait(1000);
        System.out.println("Main thread got notification"); //4
        System.out.println(ct.total); //5	
	}

	}

}

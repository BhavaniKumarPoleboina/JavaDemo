package com.multithreading;



class MyThread extends Thread{
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Seetha Thread");
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}
}
public class JoinSleep {

	public static void main(String[] args) throws InterruptedException {
		MyThread m=new MyThread();
		m.start();
		m.join();
		for(int i=0;i<10;i++) {
			System.out.println("Rama Thread");
		}
		

	}

}

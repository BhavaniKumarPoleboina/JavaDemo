package com.multithreading;


class VideoStart extends Thread implements Runnable{

	@Override
	public void run() {
		System.out.println("Runnable interface");		
	}
	
}

public class RunnThread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		VideoStart v=new VideoStart();
		System.out.println(v.getName());
//		Thread t=new Thread(v);
		v.start();
		Thread.currentThread().setName("Bhavani");
		System.out.println(Thread.currentThread().getName());
		v.setName("Bhavani1");
		v.setPriority(10);
		System.out.println(v.getPriority());
		System.out.println(v.getName());
		for(int i=0;i<5;i++) {
			System.out.println("Main method has been executed" +i);
		}
	}

}

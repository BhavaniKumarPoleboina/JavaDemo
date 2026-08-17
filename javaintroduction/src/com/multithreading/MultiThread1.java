package com.multithreading;


class Video extends Thread{
	public void run() {
		System.out.println("It is a video player!!!");
	}
}

class Music extends Thread {
	public void run() {
		System.out.println("It is a music player!!");
	}
}
class Timer extends Thread {
	public void run() {
		System.out.println("It is an Timer !!!");
	}
}

public class MultiThread1 {

	public static void main(String[] args) {
		Video v=new Video();
		Music m=new Music();
		Timer t=new Timer();
		v.start();
		m.start();
		t.start();
		
		for(int i=0;i<5;i++) {
			System.out.println("It is main methods!!!!!");
		}

	}

}

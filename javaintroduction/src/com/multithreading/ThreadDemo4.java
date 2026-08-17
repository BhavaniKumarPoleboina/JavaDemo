package com.multithreading;



class Videos extends Thread {
	
	public void run() {
		System.out.println("This is an Video player");
	}
}

class Musics extends Thread {
	
	public void run() {
		System.out.println("This is an Musics player");
	}
}

class Timers extends Thread {
	
	public void run() {
		System.out.println("This is an Timer player");
	}
}

public class ThreadDemo4 {

	public static void main(String[] args) {
		Video v=new Video();
		Musics m=new Musics();
		Timers t=new Timers();
		v.start();
		m.start();
		t.start();
	}

}

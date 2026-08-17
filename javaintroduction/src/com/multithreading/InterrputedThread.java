package com.multithreading;

class Interrputed extends Thread {
	public void run() {

		for (int i = 0; i < 20; i++) {
			System.out.println("Iam lazy thread -" + i);
		}
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			System.err.println("I got Interrupted");
		}
	}
}

public class InterrputedThread {

	public static void main(String[] args) {
		Interrputed m = new Interrputed();
		m.start();
		m.interrupt();
		System.out.println("End Of the Thread");
	}

}

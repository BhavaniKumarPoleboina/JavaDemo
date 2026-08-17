package com.multithreading;

class Display1{
	synchronized void display1() throws InterruptedException {
		for(int i=0;i<10;i++) {
			System.out.println("Display:" +i );
		     Thread.sleep(2000);
		}
		
	}
	synchronized void display2() throws InterruptedException {
		for(int i=65;i<76;i++) {
			System.out.println("Characters:" + (char)i);
			Thread.sleep(1500);
		}
	}
	
}
class Synch1 extends Thread{
	
	Display1 d;
	Synch1(Display1 d){
		this.d=d;
	}

	@Override
	public void run() {
		try {
			d.display1();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}
	
}
class Synch2 extends Thread{
	Display1 d;
	Synch2(Display1 d){
		this.d=d;
	}
	public void run() {
		try {
			d.display2();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}




public class SynchrnozDemo {

	public static void main(String[] args) {
		Display1 d=new Display1();
		Synch1 s1=new Synch1(d);
		Synch2 s2=new Synch2(d);
		s1.start();
		s2.start();

	}
}

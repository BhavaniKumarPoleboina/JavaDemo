package com.multithreading;

class Test{
	
	int i;
	boolean status=false;
	synchronized void put(int i) throws InterruptedException {
		while(status==true) {
			wait();
		}
		this.i=i;
		System.out.println("Put:"+i);
		status=true;
		notify();
	}
	synchronized void get() throws InterruptedException {
		while(status==false) {
			wait();
		}
		System.out.println("Get:"+ i);
		status=false;
		notify();
	}
	
	
	
}
class Consumer1 implements Runnable{
	Test t;
	Consumer1(Test t1){
		this.t=t1;
	}
	
	@Override
	public void run() {
		while(true) {
			
			try {
				t.get();
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
	
}
class Producer1 implements Runnable{
    Test t;
    Producer1(Test t){
    	this.t=t;
    }
	@Override
	public void run() {
		int i=1;
		while(true) {
			
			try {
				t.put(i++);
				Thread.sleep(2500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
}


public class SynchronizedDemo1 {

	public static void main(String[] args) {
		Test t=new Test();
		Consumer1 c=new Consumer1(t);
		Producer1 p=new Producer1(t);
		Thread t1=new Thread(c);
		Thread t2=new Thread(p);
		t1.start();
		t2.start();

	}

}

package com.multithreading;

class TestQueue{
	
	int i;
	boolean status=false;
	public synchronized void put(int i) throws InterruptedException {
		while (status==true) {
			wait();
		}
		this.i=i;
		System.out.println("Put:"+i);
		status=true;
		notify();
		
	}
	
	public synchronized void get() throws InterruptedException {
		while(status==false) {
			wait();
		}
		System.out.println("Get:"+i);
		status=false;
		notify();
	}

	
	

}

class Consumer implements Runnable{
	
	TestQueue q;
	Consumer(TestQueue q){
		this.q=q;
		
	}
	

	@Override
	public void run() {
		int i=1;
		while(true) {
			try {
				q.get();
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		
	}
	
}

class Producer implements Runnable {
    TestQueue q1;

    Producer(TestQueue q1) {
        this.q1 = q1;
    }

    @Override
    public void run() {
        int i = 1; // Moved initialization outside the loop
        while (true) {
            try {
                q1.put(i++);
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


public class SynchronizationDemo {

	public static void main(String[] args) {
		TestQueue q=new TestQueue();
		Consumer c=new Consumer(q);
		Producer p=new Producer(q);
		Thread t2=new Thread(p);
		Thread t1=new Thread(c);
		t1.start();
		t2.start();
		

	}

}

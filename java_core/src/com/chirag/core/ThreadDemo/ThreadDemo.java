package com.chirag.core.ThreadDemo;

public class ThreadDemo {

	public static void main(String[] args) {
		MyThread rn = new MyThread();

		Thread t1 = new Thread(rn);
		Thread t2 = new Thread(rn);
		Thread t3 = new Thread(rn);

		t1.run();
		t1.setName("Thread1");
		t2.start();
		t2.setName("Thread2");
		t3.start();
		t3.setName("Thread3");		
	}

}

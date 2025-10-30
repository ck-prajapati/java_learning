package com.chirag.core.ThreadDemo;

public class MyThread implements Runnable {

	public void run() {

		for (int i = 1; i <= 5; i++) {

			try {
				System.out.println(" Run by " + Thread.currentThread().getName() + " : " + i);
				Thread.sleep(5000);

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}
}

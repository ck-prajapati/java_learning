package com.chirag.core.ThreadDeadlock;

public class ThreadDemo2 extends Thread {

	ThreadDeadlock td = new ThreadDeadlock();

	public void run() {

		synchronized (td.name2) {
			System.out.println("Thread 2 Holding Locks 2");

			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
			}
			System.out.println("Thread 2: Waiting for lock 1...");

			synchronized (td.name1) {
				System.out.println("Thread 2: Holding lock 1 & 2...");
			}
		}
	}
}

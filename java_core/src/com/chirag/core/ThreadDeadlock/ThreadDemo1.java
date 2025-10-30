package com.chirag.core.ThreadDeadlock;

public class ThreadDemo1 extends Thread{
	ThreadDeadlock td = new ThreadDeadlock();

	public void run() {

		synchronized (td.name1) {
			System.out.println("Thread 1 Holding Locks 1");

			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
			}
			System.out.println("Thread 1: Waiting for lock 2...");

			synchronized (td.name2) {
				System.out.println("Thread 2: Holding lock 1 & 2...");
			}
		}
	}

}

package com.chirag.core.ThreadJoinAndWait;

public class ThreadJoin implements Runnable {

	@Override
	public void run() {
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println(Thread.currentThread().getName() + " " + i);

				if (Thread.currentThread().getName().equals("Thread-0")) {
					Thread.currentThread().join(500);
				} else {
					Thread.currentThread().sleep(1000);
				}

			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}

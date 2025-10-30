package com.chirag.core.ThreadJoinAndWait;

public class ThreadJoinAndWait {

	public static void main(String[] args) throws InterruptedException {
		try {
			ThreadJoin a = new ThreadJoin();
			Thread t1 = new Thread(a);
			Thread t2 = new Thread(a);
			t1.start();
			t2.start();

			t1.wait(500);
		

		} catch (Exception e) {

		}

	}

}

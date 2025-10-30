package com.chirag.core.ThreadDeadlock;



public class ThreadDeadlock {

	String name1="Hitesh";
	String name2="chirag";

	public static void main(String[] args) {
	 
	 Thread t1=new ThreadDemo1();
	 Thread t2=new ThreadDemo2();
	 t1.start();
	 t2.start();
	}

}
	
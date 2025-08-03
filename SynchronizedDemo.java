package com.codegnan.multithreading;

public class SynchronizedDemo {

	public static void main(String[] args) {
		A a = new A();
		MyThread1 mth1 = new MyThread1(a);
		MyThread2 mth2 = new MyThread2(a);
		MyThread3 mth3 = new MyThread3(a);
		mth1.setName("Thread 1");
		mth2.setName("Thread 2");
		mth3.setName("Thread 3");
		mth1.start();
		mth2.start();
		mth3.start();
	}

}

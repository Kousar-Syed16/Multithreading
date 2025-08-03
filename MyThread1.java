package com.codegnan.multithreading;

public class MyThread1 extends Thread{
	A a;

	public MyThread1(A a) {	
		this.a = a;
	}
	
	public void run() {
		a.meth();
	}
	
}

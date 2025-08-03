package com.codegnan.multithreading;

public class MyThread2 extends Thread{
	A a;

	public MyThread2(A a) {	
		this.a = a;
	}
	
	public void run() {
		a.meth();
	}

}

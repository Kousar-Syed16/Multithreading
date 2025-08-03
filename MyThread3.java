package com.codegnan.multithreading;

public class MyThread3 extends Thread{
	A a;

	public MyThread3(A a) {	
		this.a = a;
	}
	
	public void run() {
		a.meth();
	} 

}

package com.codegnan.multithreading;

public class A {
	public void meth() {
		synchronized(this) {
			System.out.println("Inside block "+Thread.currentThread().getName());
		}
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("meth method: "+Thread.currentThread().getName());
		System.out.println("meth method: "+Thread.currentThread().getName());
		System.out.println("meth method: "+Thread.currentThread().getName());
	}
}

//public synchronized void meth() {
//	for(int i=0; i<=5; i++) {
//		System.out.println(Thread.currentThread().getName());
//		try {
//			Thread.sleep(1000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
//}
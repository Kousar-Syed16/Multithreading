package com.codegnan.multithreading;

public class ClassDemo {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getPriority());
		ThreadEx my = new ThreadEx();
		Thread th = new Thread(my);
		System.out.println(th.getName()+"--------"+th.getPriority());
		th.setPriority(7);
		System.out.println(th.getName()+"--------"+th.getPriority());
		Thread th1 = new Thread(my);
		System.out.println(th.getName()+"--------"+th.getPriority());
		th1.setPriority(Thread.MAX_PRIORITY);
		System.out.println(th.getName()+"--------"+th.getPriority());	

	}

}
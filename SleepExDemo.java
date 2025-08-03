package com.codegnan.multithreading;

public class SleepExDemo {

	public static void main(String[] args) {
		SleepEx my = new SleepEx();
		Thread th = new Thread(my);
		System.out.println("Hi");
		try {
			th.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Hello");
		try {
			th.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("How");
		try {
			th.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Are you");
	}

}

package com.codegnan.multithreading;

public class YieldEx implements Runnable {
	public void run() {
		for(int i = 0; i<10; i++) {
			Thread.yield();
			System.out.println("Child Thread");
		}
	}
}

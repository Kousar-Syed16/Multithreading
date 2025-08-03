package com.codegnan.multithreading;

public class YieldExDemo {

	public static void main(String[] args) {
		YieldEx my = new YieldEx();
		Thread th = new Thread(my);
		th.start();
		for(int i = 0; i < 10; i++) {
			System.out.println("Main Thread");
		}

	}

}

package com.codegnan.multithreading;

public class MyClassDemo {

	public static void main(String[] args) {
		MyClass my = new MyClass();
		Thread th = new Thread(my);
		th.run();
		for(int i = 20; i > 10 ; i --) {
			System.out.println(i);
		}

	}

}

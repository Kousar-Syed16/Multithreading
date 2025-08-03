package com.codegnan.multithreading;

public class MyClass implements Runnable{
	public void run() {
		for(int i=0; i<=10; i++) {
			System.out.println(i);
		}
	}
}

package com.codegnan.multithreading;

public class Test {

	public static void main(String[] args) {//main
		Abc a = new Abc();
		a.start();
		for(int i = 20; i > 10; i --) {
			System.out.println(i);
		}
//		a.start();
	}

}

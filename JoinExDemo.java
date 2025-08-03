package com.codegnan.multithreading;

public class JoinExDemo {

	public static void main(String[] args) {
		JoinEx my = new JoinEx();
		Thread th = new Thread(my);
		th.start();
		try {
			th.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for(int i=0; i<10; i++) {
			System.out.println("Gazi Thread");
		}
	}

}

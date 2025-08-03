package com.codegnan.multithreading;

public class JoinEx implements Runnable{
	public void run() {
		for(int i=0;i<10;i++) {
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				
			}
			System.out.println("Kousar Thread");
		}
	}
}

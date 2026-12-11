package com.multithreading;

public class TetDemothread2 extends Thread{

	public static void main(String[] args) {
		System.out.println("main method started");
		TetDemothread2 t1 = new TetDemothread2();
		t1.start();
		for(int i=0;i<=10;i++) {
			System.out.println("main : " + i);
		}
		
		System.out.println("main method ended");

	}
	@Override
	public void run() {
		System.out.println("hello method started");
		for(int i=0;i<=10;i++) {
			System.out.println("hello : " + i);
		}
		
		System.out.println("hello method ended");
	}
	
	

}

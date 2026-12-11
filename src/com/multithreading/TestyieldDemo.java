package com.multithreading;

public class TestyieldDemo extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println("run : " + Thread.currentThread() + " -> " + i);
//			Thread.yield();
			try {
				Thread.sleep(1000);//wait for one minute
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	

	}

	public static void main(String[] args) {
		System.out.println("main method started");
		TestyieldDemo t = new TestyieldDemo();
		t.interrupt();//java.lang.InterruptedException
		// interrupt ani isthe InterruptedException vasthundii
		t.start();
		
		for(int i=0;i<=5;i++) {
			System.out.println("main : " + Thread.currentThread() + " -> " + i);
		}
		
		System.out.println("main method ended");

	}

}

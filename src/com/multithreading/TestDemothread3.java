package com.multithreading;

public class TestDemothread3 extends Thread{

	public static void main(String[] args) {
		System.out.println("main method started");
		
		 TestDemothread3 t = new  TestDemothread3();
		 t.start();
		 for(int i=0;i<=10;i++) {
			 
			 System.out.println("main : " + i);
		 }
		 
		 System.out.println("main method ended");
	}
	
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			 
			 System.out.println("run : " + i);
		 }
		 
	}

}

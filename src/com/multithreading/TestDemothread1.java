package com.multithreading;

public class TestDemothread1 {

	public static void main(String[] args) {
		System.out.println("main method strated");
		
		TestDemothread1 t1 = new TestDemothread1();
		t1.hello();
		t1.welcome();
		System.out.println("main method ended");
	}
		
		void hello() {
			System.out.println("hello method called");
		}
		
		void welcome() {
			System.out.println("welcome method called");
		}

	

}

package com.java8features;


interface In1{
	public abstract void Method1();
}
public class Testj8Lambdaex {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		In1 t = () -> {
			System.out.println("method 1 called!!");
		};
		t.Method1();
		

	}

}

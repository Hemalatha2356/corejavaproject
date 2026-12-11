package com.java8features;

interface In2{
	int addition(int a,int b);
}
public class Testj8Le {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		In2 t = (a,b) -> {
			int c= a+b;
			return c;
		};
		
		System.out.println(t.addition(100, 200));
		

	}

}

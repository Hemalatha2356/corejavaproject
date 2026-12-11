package com.java8features;

interface In4{
	void hello();
}
public class Testj8Le4 {
//{} unte better readbilty untadi
	public static void main(String[] args) {
		In4 t = () -> {
		System.out.println("Hello Guys  , java8 is more simple in java");
		System.out.println("Hello Guys..................");
	
		};
		t.hello();
		
	}

}

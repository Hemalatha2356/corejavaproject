package com.java8features;

interface In3{
	int sum(int n);
}
public class Testj8Le1 {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		In3 i = n ->n+n;
		System.out.println(i.sum(100));

	}

}

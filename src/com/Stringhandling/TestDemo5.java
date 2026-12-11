package com.Stringhandling;

public class TestDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String[] names = {"Dhoni","virat","Rahul","Ramya"};
		for(String name:names) {
			if(name.toLowerCase().startsWith("r")||name.toLowerCase().endsWith("a")) {
				System.out.println(name);
			}
		}
	}
}

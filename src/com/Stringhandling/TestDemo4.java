package com.Stringhandling;

public class TestDemo4 {

	public static void main(String[] args) {
		String[] names = {"Dhoni","virat","Rahul"};
		for(String name:names) {
			if(!name.contains("h")) {
				System.out.println(name);
			}
		}

	}

}

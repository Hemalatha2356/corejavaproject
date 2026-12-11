package com.Stringhandling;

public class Testtochararray {

	public static void main(String[] args) {
		String str = "java is simple";
		char[] ch = str.toCharArray();
		int count = 0;
		for(char c:ch) {
			System.out.println(c);
			count++;
		}
		System.out.println(count);
	}

}

package com.Stringhandling;

public class TestDemo9 {

	public static void main(String[] args) {
		String str = "java is simple in Vcube";
		String[] words = str.split("\\s");
		int count=0;
		for(String word:words) {
			count++;
			System.out.println(word);
		}
		System.out.println(count);

	}

}

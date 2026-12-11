package com.Stringhandlingpraticepro;


public class Testreversestr {

	public static void main(String[] args) {
		System.out.println("main method started");
		String str = "Hello";
		String rev=" ";
		for(int i=str.length()-1;i>=0;i--) {
			rev = rev+str.charAt(i);
		}
		System.out.println(rev);

	}

	
}

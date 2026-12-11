package com.Stringhandling;

public class TestDemo2 {

	public static void main(String[] args) {
		String s1  ="Hemalatha";
		String s2 = "hema";
		s1=s1.concat(s2);
		System.out.println(s1);
		
		String s3 = "SivaReddy";
		String s4 = "Raja";
		System.out.println(s3.concat(s4) == s3+s4);
		System.out.println(System.identityHashCode(s3.concat(s4)));//address
		System.out.println(System.identityHashCode(s3 + s4));//address
		
		

	}

}

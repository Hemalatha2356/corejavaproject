package com.Stringhandling;

public class TestDemo3 {

	public static void main(String[] args) {
		String str = "java is simple";
		System.out.println(str.codePointAt(1));
		System.out.println(str.codePointBefore(2));//97 unicode values
		System.out.println(str.codePointCount(3, 10));
		System.out.println("+++++++++++++++++++++++++++++++++++");
		String str1 = "Advaith";
		String str2 = "Abhigna";
		String str3 = "Heemalatha";
		//Compares two strings lexicographically. 
		System.out.println(str1.compareTo(str2));
		System.out.println(str2.compareTo(str3));
		
		String str4 = "java";
		String str5 = "java is simple";
		
		System.out.println(str4.compareTo(str5));
		
		System.out.println("___________________________");
		int i=10;
		int i1=20;
		String a = "java";
		String b = "Vcube";
		System.out.println(a.concat(b));
		System.out.println(a+i+i1);
		System.out.println(a+b);
		
		
		

	}

}

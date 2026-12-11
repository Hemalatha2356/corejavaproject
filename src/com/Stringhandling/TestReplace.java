package com.Stringhandling;

public class TestReplace {

	public static void main(String[] args) {
		String str = "java is simple at Vcube";
		str=str.trim();
		System.out.println(str);
		str = str.replace('a', 'A');
		System.out.println(str);
		
		str = str.replace("is","ESSSS");
		System.out.println(str);
		
		str = str.replaceAll("\\s", "");
		System.out.println(str);
		
		str = str.replaceAll("\\d", "X");
		System.out.println(str);
		
		String str1 = "Hemalatha";
		
		System.out.println(str1.substring(3));
		System.out.println(str1.substring(4,6));
		
		
	}

}

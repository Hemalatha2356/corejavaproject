package com.Stringhandling;
//wap to find the duplicate elements
public class TestDemo8 {

	public static void main(String[] args) {
		String str = "java is simple";
		System.out.println(str.indexOf('J'));
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if(str.indexOf(ch)!=str.lastIndexOf(ch)&& str.indexOf(ch)==i) {
				System.out.println(ch);
			}
		}

	}

}

package com.Stringhandlingpraticepro;

public class Removespacetostring {

	public static void main(String[] args) {
		String str = "Java is very easy";
		String result = " ";
		
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(c!=' ') {
				result=result+c;
			}
		}
		
		System.out.println(result);

	}

}

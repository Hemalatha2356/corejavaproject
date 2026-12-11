package com.Stringhandlingpraticepro;

public class Testremoveduplicatech {

	public static void main(String[] args) {
		String str = "programming";
		
		String result = "";
		
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(result.indexOf(c) == -1) {
			    result = result+c;
			}
		} 
		
		System.out.println("original String :" + str);
		System.out.println("After removing duplicates : "+ result);
		
		
			
	}

}

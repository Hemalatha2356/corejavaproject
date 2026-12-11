package com.Stringhandling;

public class Testpalindrome {

	public static void main(String[] args) {
		System.out.println("Main method started!!");
		
		String str = "madam";
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {
				String sub = str.substring(i);
				String rev = " ";
			    for (int k = sub.length() - 1; k >= 0; k--) {
	                    rev = rev + sub.charAt(k);
	            }
			}
			
		}
		

	}

}

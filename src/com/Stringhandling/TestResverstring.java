package com.Stringhandling;

import java.util.Scanner;

public class TestResverstring {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String str = sc.next();
		String rstr = "";
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			rstr = c+rstr;
		}
		
		//System.out.println("reverse of a String : " + rstr);
		
		if(str.equalsIgnoreCase(rstr)) {
			System.out.println("given String is palindrome");
		}else {
			System.out.println("the given String is not palindrome");
		}

	}

}

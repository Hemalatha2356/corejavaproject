package com.Stringhandling;

import java.util.Scanner;

public class Testconsonats {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		
		
		String str = sc.nextLine().toLowerCase();
		
		char [] ch = str.toCharArray();
		int chcount=0;
		int conscount=0;
		int vowcount=0;
		int digcount=0;
		int spacecount=0;
		
		for(char c : ch) {
			if(Character.isAlphabetic(c)) {
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
					vowcount++;
				}else {
					conscount++;
				}
				chcount++;
			}else if(Character.isDigit(c)) {
				digcount++;
			}else if(Character.isSpaceChar(c)) {
				spacecount++;
			}
			
		}
		
		System.out.println("total character count : " + chcount);
		System.out.println("total vowels count : " + vowcount);
		System.out.println("total consonat count : " + conscount);
		System.out.println("total digit count : " + digcount);
		System.out.println("total space count : " + spacecount);
	
	}

}

package com.Stringhandlingpraticepro;

import java.util.Scanner;

public class Testcountvowcons {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String str = sc.nextLine().toLowerCase();
		char[] ch = str.toCharArray();
		
		int chcount=0;
		int vowcount=0;
		int conscount=0;
		
		for(char c:ch) {
			if(Character.isAlphabetic(c)) {
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
					vowcount++;
				}else {
					conscount++;
				}
					chcount++;
			}
		}
		
		System.out.println("vowels : " + vowcount);
		System.out.println("consonats count : " + conscount);
		System.out.println("character count : " + chcount);

	}

}

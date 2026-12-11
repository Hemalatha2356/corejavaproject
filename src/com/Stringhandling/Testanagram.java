package com.Stringhandling;

import java.util.Arrays;
import java.util.Scanner;

//wap on Anagram?
//slient --> listen ==> true
//eat --> tea ==> true
public class Testanagram {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new  Scanner(System.in);
		
		System.out.println("Enter a first string : ");
		String str1 = sc.next();
		
		System.out.println("Enter a second String : ");
		String str2 = sc.next();
		
		if(str1.length()!=str2.length()) {
			System.out.println("it is not Anagram!!");
			return;
		}
		
		char [] ch1 = str1.toCharArray();
		char [] ch2 = str2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if(Arrays.equals(ch1, ch2)) {
			System.out.println("the given strings are anagrams!!");
		}else {
			System.out.println("not anagrams!!");
		}
		
	}

}

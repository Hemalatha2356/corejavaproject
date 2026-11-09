package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestcountvowelDemo {

	public static void main(String[] args) {
		String str = "Hello world";
		Set<Character> vowel = new HashSet<>();
		vowel.add('a');
		vowel.add('e');
		vowel.add('i');
		vowel.add('o');
		vowel.add('u');
		System.out.println(vowel);
		int vowelCount=0;
		int consonatcount=0;
		
		
		for(int i=0;i<str.length();i++) {
			char ch = Character.toLowerCase(str.charAt(i));
			
			if(Character.isLetter(ch)) {
				if(vowel.contains(ch)) {
					vowelCount++;
				}else {
					consonatcount++;
				}
				
			}
			
		}
		
		System.out.println("vowels count : "+vowelCount);
		
		System.out.println("consonatcount : "+consonatcount);
		

	}

}

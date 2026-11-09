package com.collections;

import java.util.ArrayList;
import java.util.Collections;

public class TestAnagaram {

	public static void main(String[] args) {
		String str1 = "listen";
		String str2 = "slient";
		
		ArrayList<Character> list1 = new ArrayList<>();
		ArrayList<Character> list2 = new ArrayList<>();
		
		for(char ch:str1.toCharArray()) {
			list1.add(ch);
		}
		System.out.println(list1);
		for(char ch:str2.toCharArray()) {
			list2.add(ch);
		}
		
		
		System.out.println(list2);
		
		Collections.sort(list1);
		Collections.sort(list2);
		
		System.out.println("before sorting");
		System.out.println(list1);
		System.out.println(list2);
		
		
		if(list1.equals(list2)) {
			System.out.println("Anagram");
		}else {
			System.out.println("not anagram");
		}
		
//		if(str1.length()==str2.length()&&list2.isEmpty()) {
//			System.out.println("Anagram");
//		}else {
//			System.out.println("not Anagram");
//		}

	}

}

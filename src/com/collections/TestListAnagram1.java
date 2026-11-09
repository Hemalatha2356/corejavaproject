package com.collections;

import java.util.ArrayList;
import java.util.Collections;

public class TestListAnagram1 {

	public static void main(String[] args) {
		String str1 = "race";
		String str2 = "care";
		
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
			System.out.println("anagram");
		}else {
			System.out.println("not anagram");
		}

	}

}
